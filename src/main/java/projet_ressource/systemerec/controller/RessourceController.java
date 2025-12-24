package projet_ressource.systemerec.controller;

import projet_ressource.systemerec.dao.RessourceDAO;
import projet_ressource.systemerec.modele.Ressource;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class RessourceController {
    private static RessourceDAO ressourceDAO;
    public RessourceController(Connection conn) {
        this.ressourceDAO = new RessourceDAO(conn);
    }

    public List<Ressource> afficherSesRessources(int idE) throws SQLException {
        return ressourceDAO.getRessourcesParEnseignant(idE);
    }
    public List<Ressource> modererRessources(int idEnseignant) throws SQLException {
        return ressourceDAO.getRessourcesNonModereesPar(idEnseignant);
    }
    public void addRessource(Ressource ressource , int ide) throws SQLException {
        ressourceDAO.addRessource(ressource,ide);
    }
    public void updateRessource(Ressource ressource) throws SQLException {
        ressourceDAO.updateRessource(ressource);
    }
    public void deleteRessource(int id)throws SQLException {
        ressourceDAO.deleteRessource(id);
    }
    public void refuserRessource(int id) throws SQLException {
        ressourceDAO.refuserRessource(id);
    }
    public void validerRessource(int id) throws SQLException {
        ressourceDAO.validerRessource(id);
    }
    }

