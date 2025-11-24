package model;

import service.ServicePortefeuille;

public class TransactionAirtime extends Transaction {
    private final String numeroTelephone;
    private final double montant;

    public TransactionAirtime(String idCompteSource, String numeroTelephone, double montant) {
        super(idCompteSource);
        this.numeroTelephone = numeroTelephone;
        this.montant = montant;
    }

    public String getNumeroTelephone() { return numeroTelephone; }
    public double getMontant() { return montant; }

    @Override
    public boolean traiter(ServicePortefeuille service) {
        Compte source = service.getCompteParId(idCompteSource);
        if (source == null) return false;
        synchronized (service) {
            if (!source.retirer(montant)) return false;
            // Simulation : achat de crédit, aucun compte crédité côté opérateur
            service.ajouterTransaction(this);
            return true;
        }
    }

    @Override
    public String resume() {
        return String.format("AIRTIME %s -> %s : %.2f", idCompteSource, numeroTelephone, montant);
    }
}
