package ecommerce;


public class Commande {

    private static int nbCommandes = 0; 

    private final int numero;          
    private Client client;             
    private Produit produit;
    private int quantite;

    public Commande(Client client, Produit produit, int quantite) {
        nbCommandes++;
        this.numero = nbCommandes;
        this.client = client;
        this.produit = produit;
        this.quantite = quantite;
    }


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

