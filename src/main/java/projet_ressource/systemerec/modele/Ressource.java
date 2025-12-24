package projet_ressource.systemerec.modele;

import java.util.Date;

public class Ressource {
    private int id;
    private String categorie;
    private String difficulte;
    private String titre;
    private String description;
    private String motCle;
    private Date datePublication;
    private Date dateSoumise;
    private String statut;
    private int id_utilisateur;
    private String lien;
    private double moyennedesnotes;
    private int nbvues;


    // --- Constructeurs ---
    public Ressource(String titre, String description) {
        // Constructeur vide
    }

    public Ressource(int id, String categorie, String difficulte, String titre,
                     String description,  String motCle,
                     Date datePublication, Date dateSoumise,
                     String statut,int id_utilisateur, String lien,
                     double moyennedesnotes, int nbvues) {
        this.id = id;
        this.categorie = categorie;
        this.difficulte = difficulte;
        this.titre = titre;
        this.description = description;

        this.motCle = motCle;
        this.datePublication = datePublication;
        this.dateSoumise = dateSoumise;
        this.statut = statut;
        this.id_utilisateur = id_utilisateur;
        this.lien = lien;
        this.moyennedesnotes = moyennedesnotes;
        this.nbvues = nbvues;
    }

    public Ressource(String categorie, String difficulte, String titre,
                     String description,  String motCle,
                     String lien, Date dateSoumise, Date datePublication,
                     String statut, int id_utilisateur) {
        this.categorie = categorie;
        this.difficulte = difficulte;
        this.titre = titre;
        this.description = description;

        this.motCle = motCle;
        this.lien = lien;
        this.dateSoumise = dateSoumise;
        this.datePublication = datePublication;
        this.statut = statut;
        this.id_utilisateur = id_utilisateur;
        this.moyennedesnotes = 0.0; // Par défaut
        this.nbvues = 0;             // Par défaut
    }

    // --- Getters et Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getDifficulte() { return difficulte; }
    public void setDifficulte(String difficulte) { this.difficulte = difficulte; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }


    public String getMotCle() { return motCle; }
    public void setMotCle(String motCle) { this.motCle = motCle; }

    public Date getDatePublication() { return datePublication; }
    public void setDatePublication(Date datePublication) { this.datePublication = datePublication; }

    public Date getDateSoumise() { return dateSoumise; }
    public void setDateSoumise(Date dateSoumise) { this.dateSoumise = dateSoumise; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getLien() { return lien; }
    public void setLien(String lien) { this.lien = lien; }

    public int getId_utilisateur() { return id_utilisateur; }
    public void setId_utilisateur(int id_utilisateur) { this.id_utilisateur = id_utilisateur; }

    public double getMoyennedesnotes() { return moyennedesnotes; }
    public void setMoyennedesnotes(double moyennedesnotes) { this.moyennedesnotes = moyennedesnotes; }

    public int getNbvues() { return nbvues; }
    public void setNbvues(int nbvues) { this.nbvues = nbvues; }
}




