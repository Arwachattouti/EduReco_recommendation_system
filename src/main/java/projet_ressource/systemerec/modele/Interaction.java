package projet_ressource.systemerec.modele;

import java.util.Date;

public class Interaction {
    private long id;
    private int note;
    private Utilisateur utilisateur;  // étudiant
    private Ressource ressource;
    private Date dateConsultation;

    public Interaction() {}

    public Interaction(long id, int note, Utilisateur utilisateur, Ressource ressource, Date dateConsultation) {
        this.id = id;
        this.note = note;
        this.utilisateur = utilisateur;
        this.ressource = ressource;
        this.dateConsultation = dateConsultation;
    }

    // Getters & Setters

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public int getNote() { return note; }
    public void setNote(int note) { this.note = note; }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    public Ressource getRessource() { return ressource; }
    public void setRessource(Ressource ressource) { this.ressource = ressource; }

    public Date getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(Date dateConsultation) { this.dateConsultation = dateConsultation; }

    public long getIdUtilisateur() {
        if (utilisateur == null) {
            throw new IllegalStateException("Utilisateur est null dans l'objet Interaction.");
        }
        return utilisateur.getId();
    }

    public long getIdRessource() {
        if (ressource == null) {
            throw new IllegalStateException("Ressource est null dans l'objet Interaction.");
        }
        return ressource.getId();
    }


    @Override
    public String toString() {
        String nomUtilisateur = (utilisateur != null) ? utilisateur.getNom() : "inconnu";
        String titreRessource = (ressource != null) ? ressource.getTitre() : "inconnue";

        return "Interaction{" +
                "id=" + id +
                ", note=" + note +
                ", utilisateur=" + nomUtilisateur +
                ", ressource=" + titreRessource +
                ", date=" + dateConsultation +
                '}';
    }
}

