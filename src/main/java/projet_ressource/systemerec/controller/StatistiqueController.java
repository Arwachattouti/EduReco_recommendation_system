package projet_ressource.systemerec.controller;
import projet_ressource.systemerec.dao.*;
import java.sql.Connection;
import java.sql.SQLException;
public class StatistiqueController {
    private RessourceDAO ressourceDAO;
    private InteractionDAO interactionDAO;

    public StatistiqueController(Connection conn) {
        this.ressourceDAO = new RessourceDAO(conn);
        this.interactionDAO = new InteractionDAO(conn);
          }
    public int afficherStatistiquesPerso() throws SQLException {
        return  ressourceDAO.nbRessources();
    }
    public int afficherRessourcesConsultees(int id) throws SQLException {
        return interactionDAO. getInteractionsParUtilisateur(id);

    }

}