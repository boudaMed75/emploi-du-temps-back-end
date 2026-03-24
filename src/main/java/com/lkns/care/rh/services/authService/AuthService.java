package com.lkns.care.rh.services.authService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.lkns.care.rh.dto.AuthReqDto;
import com.lkns.care.rh.models.Utilisateur;

public interface AuthService {

    /**
     * Authentifie un utilisateur et retourne ses informations avec un token JWT
     * @param req DTO contenant les credentials de l'utilisateur
     * @param response Réponse HTTP pour ajouter le cookie de refresh token
     * @return Object pouvant être soit AdminInfosReqDto soit UserInfosReqDto selon le rôle
     */
    Object authenticate(AuthReqDto req, HttpServletResponse response);

    /**
     * Sauvegarde le token JWT pour un utilisateur
     * @param utilisateur L'utilisateur authentifié
     * @param jwtToken Le token JWT généré
     */
    void saveUserToken(Utilisateur utilisateur, String jwtToken);

    /**
     * Révoque tous les tokens valides d'un utilisateur
     * @param utilisateur L'utilisateur dont les tokens doivent être révoqués
     */
    void revokeAllUserTokens(Utilisateur utilisateur);

    /**
     * Rafraîchit le token d'accès à partir du refresh token
     * @param request Requête HTTP contenant le cookie de refresh token
     * @param response Réponse HTTP pour envoyer le nouveau token
     * @throws IOException En cas d'erreur d'écriture dans la réponse
     */
    void refreshToken(HttpServletRequest request, HttpServletResponse response) throws IOException;
}