package projet_ressource.systemerec.modele;
public class Utilisateur {
    private int id;
    private String nom;
    private String email;
    private String mdp;
    private Role role;

    public Utilisateur() {}

    public Utilisateur(int id, String nom, String email, String mdp, Role role) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.mdp = mdp;
        this.role = role;
    }
    public Utilisateur(String nom, String email, String mdp, Role role) {
        this.nom = nom;
        this.email = email;
        this.mdp = mdp;
        this.role = role;
    }
    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                '}';
    }
}

