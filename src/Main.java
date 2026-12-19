import ecommerce.Catalogue;
import ecommerce.Client;
import ecommerce.Commande;
import ecommerce.Produit;
import ecommerce.StockInsuffisantException;

import ferme.Agriculture;
import ferme.Elevage;
import ferme.Ferme;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Ferme ferme;
    static Catalogue catalogue;
    static Client client;

    public static void main(String[] args) {

        System.out.println("===== BIENVENUE DANS E-FARM =====");

        // Nom de la ferme : on redemande tant qu'il est invalide
        while (ferme == null) {
            System.out.print("Nom de la ferme : ");
            String nomFerme = scanner.nextLine();

            try {
                ferme = new Ferme(nomFerme);
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }

        // Client : on redemande tant que le nom ou le solde est invalide

        while (client == null) {
            System.out.print("Nom du client : ");
            String nomClient = scanner.nextLine();

            System.out.print("Solde du client : ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Erreur : Entrez un nombre valide.");
                scanner.nextLine();
                continue;
            }

            double solde = scanner.nextDouble();
            scanner.nextLine();

            try {
                client = new Client(nomClient, solde);
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }

        catalogue = new Catalogue();

        int choix = -1;

        for (; choix != 0;) {

            System.out.println("\n===== MENU E-FARM =====");
            System.out.println("1. Ajouter une agriculture");
            System.out.println("2. Ajouter un elevage");
            System.out.println("3. Afficher la ferme");
            System.out.println("4. Recolter les produits");
            System.out.println("5. Afficher le catalogue");
            System.out.println("6. Passer une commande");
            System.out.println("7. Afficher le solde");
            System.out.println("0. Quitter");

            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    ajouterAgriculture();
                    break;

                case 2:
                    ajouterElevage();
                    break;

                case 3:
                    ferme.afficher();
                    break;

                case 4:
                    recolter();
                    break;

                case 5:
                    catalogue.afficher();
                    break;

                case 6:
                    passerCommande();
                    break;

                case 7:
                    System.out.println(
                            "Solde : " + client.getSolde() + " DA");
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
        }

        scanner.close();
    }

    static void ajouterAgriculture() {

        System.out.println("\n===== AGRICULTURE =====");

        System.out.print("Nom du produit : ");
        String nom = scanner.nextLine();

        System.out.print("Quantite : ");
        double quantite = scanner.nextDouble();

        System.out.print("Prix unitaire : ");
        double prix = scanner.nextDouble();

        System.out.print("Surface (ha) : ");
        double surface = scanner.nextDouble();

        if (quantite > 0 && prix > 0 && surface > 0) {

            try {
                Agriculture a = new Agriculture(
                        nom, quantite, prix, surface);

                ferme.ajouter(a);
                System.out.println("Agriculture ajoutee !");

            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }

        } else {
            System.out.println("Les valeurs doivent etre positives.");
        }
    }

    static void ajouterElevage() {

        System.out.println("\n===== ELEVAGE =====");

        System.out.print("Nom du produit : ");
        String nom = scanner.nextLine();

        System.out.print("Quantite : ");
        double quantite = scanner.nextDouble();

        System.out.print("Prix unitaire : ");
        double prix = scanner.nextDouble();

        System.out.print("Nombre d'animaux : ");
        int nbAnimaux = scanner.nextInt();

        if (quantite > 0 && prix > 0 && nbAnimaux > 0) {

            try {
                Elevage e = new Elevage(
                        nom, quantite, prix, nbAnimaux);

                ferme.ajouter(e);
                System.out.println("Elevage ajoute !");

            } catch (IllegalArgumentException ex) {
                System.out.println("Erreur : " + ex.getMessage());
            }

        } else {
            System.out.println("Les valeurs doivent etre positives.");
        }
    }

    static void recolter() {

        for (Produit p : ferme.recolterTout()) {
            catalogue.ajouter(p);
        }

        System.out.println("Produits ajoutes au catalogue !");
    }

    static void passerCommande() {

        System.out.println("\n===== COMMANDE =====");

        catalogue.afficher();

        System.out.print("Nom du produit : ");
        String nom = scanner.nextLine();

        Produit p = catalogue.chercher(nom);

        if (p == null) {
            System.out.println("Produit introuvable.");
            return;
        }

        System.out.print("Quantite souhaitee : ");
        int quantite = scanner.nextInt();

        if (quantite <= 0) {
            System.out.println("Quantite invalide.");
            return;
        }

        try {
            Commande commande = client.commander(p, quantite);

            System.out.println("Commande effectuee !");
            System.out.println(commande);
            System.out.println("Solde : " + client.getSolde());

        } catch (StockInsuffisantException | IllegalStateException e) {
            System.out.println("Commande impossible : " + e.getMessage());
        }
    }
}