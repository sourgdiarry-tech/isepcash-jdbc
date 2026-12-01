package sn.isep.isepcash;

public class Membre {
    private int id;
    private String nom;
    private String telephone;
    private int idComite;

    public Membre(int id, String nom, String telephone, int idComite) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
        this.idComite = idComite;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getTelephone() { return telephone; }
    public int getIdComite() { return idComite; }

    @Override
    public String toString() {
        return id + " - " + nom + " (" + telephone + ") - Comite : " + idComite;
    }
}