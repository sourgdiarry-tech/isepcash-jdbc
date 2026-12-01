package sn.isep.isepcash;

public class Compte {
...
public class Compte {
    private int id;
    private String titulaire;
    private double solde;

    public Compte(int id, String titulaire, double solde) {
        this.id = id;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public int getId() { return id; }
    public String getTitulaire() { return titulaire; }
    public double getSolde() { return solde; }

    public void setSolde(double solde) { this.solde = solde; }

    @Override
    public String toString() {
        return id + " - " + titulaire + " : " + solde + " FCFA";
    }
}