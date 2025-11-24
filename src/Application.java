import model.*;
import service.ServicePortefeuille;
import java.util.*;

public class Application {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ServicePortefeuille service = new ServicePortefeuille();

    public static void main(String[] args) {
        initialiserExemples();
        boolean quitter = false;
        while (!quitter) {
            afficherMenu();
            String ligne = scanner.nextLine();
            int choix = -1;
            try { choix = Integer.parseInt(ligne); } catch (Exception e) { System.out.println("Entrée invalide."); continue; }
            switch (choix) {
                case 1: listerComptes(); break;
                case 2: creerUtilisateurEtCompte(); break;
                case 3: deposer(); break;
                case 4: envoyerArgent(); break;
                case 5: acheterAirtime(); break;
                case 6: listerTransactions(); break;
                case 0: quitter = true; break;
                default: System.out.println("Choix invalide.");
            }
        }
        System.out.println("Au revoir !");
    }

    private static void afficherMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Lister les comptes");
        System.out.println("2. Créer un utilisateur et son compte");
        System.out.println("3. Déposer de l'argent sur un compte");
        System.out.println("4. Envoyer de l'argent");
        System.out.println("5. Acheter du crédit (airtime)");
        System.out.println("6. Lister les transactions");
        System.out.println("0. Quitter");
        System.out.print("Choix: ");
    }

    private static void initialiserExemples() {
        Utilisateur u1 = new Utilisateur("U1", "Alice", "243810000001");
        Utilisateur u2 = new Utilisateur("U2", "Bob", "243810000002");
        service.ajouterUtilisateur(u1); service.ajouterUtilisateur(u2);
        Compte c1 = new Compte("C1", u1);
        Compte c2 = new Compte("C2", u2);
        service.ajouterCompte(c1); service.ajouterCompte(c2);
        c1.deposer(1000);
    }

    private static void listerComptes() {
        System.out.println("Comptes:");
        service.listerComptes().forEach(System.out::println);
    }

    private static void creerUtilisateurEtCompte() {
        System.out.print("ID utilisateur: "); String id = scanner.nextLine();
        System.out.print("Nom: "); String nom = scanner.nextLine();
        System.out.print("Téléphone: "); String tel = scanner.nextLine();
        Utilisateur u = new Utilisateur(id, nom, tel);
        service.ajouterUtilisateur(u);
        System.out.print("ID compte: "); String idCompte = scanner.nextLine();
        Compte c = new Compte(idCompte, u);
        service.ajouterCompte(c);
        System.out.println("Créé : " + c);
    }

    private static void deposer() {
        System.out.print("ID compte: "); String id = scanner.nextLine();
        Compte c = service.getCompteParId(id);
        if (c == null) { System.out.println("Compte introuvable"); return; }
        System.out.print("Montant: "); double m = Double.parseDouble(scanner.nextLine());
        try {
            c.deposer(m);
            System.out.println("Nouveau solde: " + String.format("%.2f", c.getSolde()));
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private static void envoyerArgent() {
        System.out.print("Compte source (id): "); String source = scanner.nextLine();
        System.out.print("Compte destination (id): "); String dest = scanner.nextLine();
        System.out.print("Montant: "); double montant = Double.parseDouble(scanner.nextLine());
        TransactionEnvoi t = new TransactionEnvoi(source, dest, montant);
        boolean ok = service.traiterTransaction(t);
        System.out.println(ok ? "Envoi effectué." : "Échec de l'envoi (solde ou comptes).");
    }

    private static void acheterAirtime() {
        System.out.print("Compte source (id): "); String source = scanner.nextLine();
        System.out.print("Numéro téléphone: "); String tel = scanner.nextLine();
        System.out.print("Montant: "); double montant = Double.parseDouble(scanner.nextLine());
        TransactionAirtime t = new TransactionAirtime(source, tel, montant);
        boolean ok = service.traiterTransaction(t);
        System.out.println(ok ? "Achat de crédit effectué." : "Échec (solde insuffisant).");
    }

    private static void listerTransactions() {
        System.out.println("Transactions:");
        service.toutesLesTransactions().forEach(tx ->
            System.out.println(tx.getDateHeure() + " - " + tx.resume())
        );
    }
}
