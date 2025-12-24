package projet_ressource.systemerec.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Configuration {
    private static final String URL = "jdbc:mysql://localhost:3306/sysrec_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        try {
            // Essayer de récupérer la connexion
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion réussie à la base de données !");
            return conn;
        } catch (SQLException e) {
            // Gérer l'exception et afficher un message plus détaillé
            System.err.println("Erreur lors de la connexion à la base de données : " + e.getMessage());
            throw e; // Relancer l'exception pour que l'appelant puisse la gérer
        }
    }
}

