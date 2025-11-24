package model;

import service.ServicePortefeuille;

public class TransactionEnvoi extends Transaction {
    private final String idCompteDestination;
    private final double montant;

    public TransactionEnvoi(String idCompteSource, String idCompteDestination, double montant) {
        super(idCompteSource);
        this.idCompteDestination = idCompteDestination;
        this.montant = montant;
    }

    public String getIdCompteDestination() { return idCompteDestination; }
    public double getMontant() { return montant; }

    @Override
    public boolean traiter(ServicePortefeuille service) {
        Compte source = service.getCompteParId(idCompteSource);
        Compte destination = service.getCompteParId(idCompteDestination);
        if (source == null || destination == null) return false;
        synchronized (service) {
            if (!source.retirer(montant)) return false;
            destination.deposer(montant);
            service.ajouterTransaction(this);
            return true;
        }
    }

    @Override
    public String resume() {
        return String.format("ENVOI %s -> %s : %.2f", idCompteSource, idCompteDestination, montant);
    }
}
