package sn.isep.isepcash;

public class Comite {
    private int id;
    private String nom;
    private double montantCotisation;
    private int tourActuel;

    public Comite(int id, String nom, double montantCotisation, int tourActuel) {
        this.id = id;
        this.nom = nom;
        this.montantCotisation = montantCotisation;
        this.tourActuel = tourActuel;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public double getMontantCotisation() { return montantCotisation; }
    public int getTourActuel() { return tourActuel; }

    public void setTourActuel(int tourActuel) { this.tourActuel = tourActuel; }

    @Override
    public String toString() {
        return id + " - " + nom + " : " + montantCotisation + " FCFA - Tour : " + tourActuel;
    }
}