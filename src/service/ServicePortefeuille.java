package service;

import model.*;
import java.util.*;

public class ServicePortefeuille {
    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private final List<Compte> comptes = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();

    // CRUD Utilisateur
    public void ajouterUtilisateur(Utilisateur u) { utilisateurs.add(u); }
    public Utilisateur getUtilisateurParId(String id) {
        return utilisateurs.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }
    public boolean modifierNomUtilisateur(String id, String nouveauNom) {
        Utilisateur u = getUtilisateurParId(id); if (u == null) return false;
        u.setNom(nouveauNom); return true;
    }
    public boolean supprimerUtilisateur(String id) {
        return utilisateurs.removeIf(u -> u.getId().equals(id));
    }

    // CRUD Compte
    public void ajouterCompte(Compte c) { comptes.add(c); }
    public Compte getCompteParId(String id) {
        return comptes.stream().filter(c -> c.getIdCompte().equals(id)).findFirst().orElse(null);
    }
    public boolean supprimerCompte(String id) { return comptes.removeIf(c -> c.getIdCompte().equals(id)); }

    // Transactions
    public void ajouterTransaction(Transaction t) { transactions.add(t); }
    public List<Transaction> toutesLesTransactions() { return Collections.unmodifiableList(transactions); }

    // Traitement métier
    public boolean traiterTransaction(Transaction t) {
        return t.traiter(this);
    }

    // Helpers
    public List<Utilisateur> listerUtilisateurs() { return Collections.unmodifiableList(utilisateurs); }
    public List<Compte> listerComptes() { return Collections.unmodifiableList(comptes); }
}
