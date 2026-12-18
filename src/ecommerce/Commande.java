package ecommerce;

// Une commande : un client achete une quantite d'un produit
public class Commande {

    private static int nbCommandes = 0; // compteur statique

    private final int numero;           // ne change jamais
    private Client client;              // association : la commande connait son client
    private Produit produit;
    private int quantite;

    public Commande(Client client, Produit produit, int quantite) {
        nbCommandes++;
        this.numero = nbCommandes;
        this.client = client;
        this.produit = produit;
        this.quantite = quantite;
    }

    // Total TTC = prix x quantite + TVA
    public double getTotal() {
        return produit.prixTTC(quantite);
    }

    public static int getNbCommandes() {
        return nbCommandes;
    }

    @Override
    public String toString() {
        return "Commande n" + numero + " : " + client.getNom() + " achete " + quantite + " x "
                + produit.getNom() + " = " + String.format("%.2f", getTotal()) + " DA (TVA incluse)";
    }
}

