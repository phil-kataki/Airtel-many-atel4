package model;

public class Compte {
    private final String idCompte;
    private final Utilisateur proprietaire;
    private double solde;

    public Compte(String idCompte, Utilisateur proprietaire) {
        this.idCompte = idCompte;
        this.proprietaire = proprietaire;
        this.solde = 0.0;
    }

    public String getIdCompte() { return idCompte; }
    public Utilisateur getProprietaire() { return proprietaire; }
    public double getSolde() { return solde; }

    public void deposer(double montant) {
        if (montant <= 0) throw new IllegalArgumentException("Le montant doit être > 0");
        solde += montant;
    }

    public boolean retirer(double montant) {
        if (montant <= 0) throw new IllegalArgumentException("Le montant doit être > 0");
        if (montant > solde) return false;
        solde -= montant;
        return true;
    }

    @Override
    public String toString() {
        return "Compte{" +
                "idCompte='" + idCompte + '\'' +
                ", proprietaire=" + proprietaire.getNom() +
                ", solde=" + String.format("%.2f", solde) +
                '}';
    }
}
