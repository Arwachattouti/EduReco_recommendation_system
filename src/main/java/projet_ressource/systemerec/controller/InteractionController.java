package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.*;
import projet_ressource.systemerec.modele.*;

import java.sql.Connection;
import java.sql.SQLException;

public class InteractionController {
    private InteractionDAO interactionDAO;

    public InteractionController(Connection conn) {
        this.interactionDAO = new InteractionDAO(conn);
    }

    public void ajouterInteraction(Interaction i) throws SQLException {
        interactionDAO.ajouterInteraction(i);
    }
/*
    public List<Interaction> afficherInteraction(Ressource r) throws SQLException {
        return interactionDAO.getInteractionsParRessource(r.getId());
    }

    public List<Interaction> afficherInteractionsEtudiant(Utilisateur u) throws SQLException {
        return interactionDAO.getInteractionsParUtilisateur(u.getId());
    }*/
}