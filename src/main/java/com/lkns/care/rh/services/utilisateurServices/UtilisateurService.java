package com.lkns.care.rh.services.utilisateurServices;

import java.util.List;

import com.lkns.care.rh.models.Utilisateur;

public interface UtilisateurService<T extends Utilisateur> {
    T create(T utilisateur);
    T update(Integer id, T utilisateur);
    void delete(Integer id);
    T getById(Integer id);
    List<T> getAll();
}
