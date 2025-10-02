package com.lkns.care.rh;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.lkns.care.rh.dao.UtilisateurDao;
import com.lkns.care.rh.models.Administrateur;
import com.lkns.care.rh.models.Enseignant;
import com.lkns.care.rh.models.Role;

@SpringBootApplication
public class RhApplication {

	public static void main(String[] args) {
		SpringApplication.run(RhApplication.class, args);
	}

	@Bean
    CommandLineRunner initUsers(UtilisateurDao utilisateurRepository, 
                              PasswordEncoder passwordEncoder) {
        return args -> {
            // Vérifier si les utilisateurs existent déjà
            if (utilisateurRepository.findByEmail("admin1@lkns.care").isEmpty()) {
                // Admin 1
                Administrateur admin1 = new Administrateur();
                admin1.setNom("Dupont");
                admin1.setPrenom("Jean");
                admin1.setEmail("admin1@lkns.care");
                admin1.setPassWord(passwordEncoder.encode("Admin123@"));
                admin1.setRole(Role.ADMIN);
                utilisateurRepository.save(admin1);
            }

            if (utilisateurRepository.findByEmail("admin2@lkns.care").isEmpty()) {
                // Admin 2
                Administrateur admin2 = new Administrateur();
                admin2.setNom("Martin");
                admin2.setPrenom("Sophie");
                admin2.setEmail("admin2@lkns.care");
                admin2.setPassWord(passwordEncoder.encode("Admin456@"));
                admin2.setRole(Role.ADMIN);
                utilisateurRepository.save(admin2);
            }

            if (utilisateurRepository.findByEmail("enseignant1@lkns.care").isEmpty()) {
                // Enseignant
                Enseignant enseignant = new Enseignant();
                enseignant.setNom("Leroy");
                enseignant.setPrenom("Pierre");
                enseignant.setEmail("enseignant1@lkns.care");
                enseignant.setPassWord(passwordEncoder.encode("Enseignant789@"));
                enseignant.setRole(Role.ENSEIGNANT);
                enseignant.setSpecialite("Informatique");
                utilisateurRepository.save(enseignant);
            }
        };
	}

}
