package com.lkns.care.rh.services.authService;

import java.io.IOException;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lkns.care.rh.config.JwtService;
import com.lkns.care.rh.dao.TokenDao;
import com.lkns.care.rh.dao.UtilisateurDao;
import com.lkns.care.rh.dto.AuthReqDto;
import com.lkns.care.rh.dto.auth.AdminAuthResDto;
import com.lkns.care.rh.dto.auth.EnseignatAuthResponseDto;
import com.lkns.care.rh.exception.EntityNotFoundException;
import com.lkns.care.rh.models.Enseignant;
import com.lkns.care.rh.models.Role;
import com.lkns.care.rh.models.Token;
import com.lkns.care.rh.models.Utilisateur;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Service
@AllArgsConstructor

public class AuthServiceImpl implements AuthService {

    private final UtilisateurDao utilisateurDao;
    private final TokenDao tokenDao;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtServices;
    private final AuthenticationManager authenticationManager;
    private final ModelMapper modelMapper;

    @Override
    public Object authenticate(AuthReqDto req, HttpServletResponse response) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(),
                        req.getPassword()));

        Utilisateur utilisateur = utilisateurDao.findByEmail(req.getUsername())
                .orElseThrow(() -> new EntityNotFoundException("Aucun Compte Trouvé Dans Notre Serveur"));

        String jwtToken = jwtServices.generateToken(utilisateur);
        String refreshToken = jwtServices.generateRefreshToken(utilisateur);

        saveUserToken(utilisateur, jwtToken);

        Cookie refreshTokenCookie = new Cookie("refreshToken", refreshToken);
        refreshTokenCookie.setHttpOnly(true);
        refreshTokenCookie.setSecure(true);
        refreshTokenCookie.setPath("/api/klns-care/v1/auth/refresh");
        refreshTokenCookie.setMaxAge(604800); // 7 days in seconds
        response.addCookie(refreshTokenCookie);

        if (utilisateur instanceof Enseignant) {
            return EnseignatAuthResponseDto.builder()
                    .id(utilisateur.getId())
                    .nom(utilisateur.getNom())
                    .prenom(utilisateur.getPrenom())
                    .email(utilisateur.getEmail())
                    .role(utilisateur.getRole())
                    .accessToken(jwtToken)
                    .specialite(((Enseignant) utilisateur).getSpecialite())
                    .build();
        } else {
            return AdminAuthResDto.builder()
                    .id(utilisateur.getId())
                    .nom(utilisateur.getNom())
                    .prenom(utilisateur.getPrenom())
                    .email(utilisateur.getEmail())
                    .role(utilisateur.getRole())
                    .accessToken(jwtToken)
                    .build();
        }

    }

    @Override
    public void saveUserToken(Utilisateur utilisateur, String jwtToken) {

        Token token = new Token();
        token.setUtilisateur(utilisateur);
        token.setToken(jwtToken);
        token.setExpired(false);
        token.setRevoked(false);
        tokenDao.save(token);

    }

    @Override
    public void revokeAllUserTokens(Utilisateur utilisateur) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'revokeAllUserTokens'");
    }

    @Override
    public void refreshToken(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Récupérer le refresh token depuis le cookie
        Cookie[] cookies = request.getCookies();
        String refreshToken = null;
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("refreshToken".equals(cookie.getName())) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
        }

        if (refreshToken == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Refresh token manquant");
            return;
        }

        String userEmail = jwtServices.extractUsername(refreshToken);
        if (userEmail != null) {
            var user = this.utilisateurDao.findByEmail(userEmail)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            if (jwtServices.isTokenValid(refreshToken, user)) {
                var accessToken = jwtServices.generateToken(user);
                revokeAllUserTokens(user);
                saveUserToken(user, accessToken);

                // Return appropriate DTO based on user type
                Object authResponse;
                if (user.getRole() == Role.ADMIN) {
                    authResponse = AdminAuthResDto.builder()
                            .id(user.getId())
                            .nom(user.getNom())
                            .prenom(user.getPrenom())
                            .email(user.getEmail())
                            .role(user.getRole())
                            .accessToken(accessToken)
                            .build();
                } else if (user.getRole() == Role.ENSEIGNANT) {
                    authResponse = EnseignatAuthResponseDto.builder()
                            .id(user.getId())
                            .nom(user.getNom())
                            .prenom(user.getPrenom())
                            .email(user.getEmail())
                            .role(user.getRole())
                            .accessToken(accessToken)
                            .specialite(user instanceof Enseignant ? ((Enseignant) user).getSpecialite() : null)
                            .build();
                } else {
                    authResponse = AdminAuthResDto.builder()
                            .id(user.getId())
                            .nom(user.getNom())
                            .prenom(user.getPrenom())
                            .email(user.getEmail())
                            .role(user.getRole())
                            .accessToken(accessToken)
                            .build();
                }
                new ObjectMapper().writeValue(response.getOutputStream(), authResponse);
            } else {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Refresh token invalide");
            }
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Email utilisateur non trouvé dans le token");
        }
    }

}
