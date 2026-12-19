package ecommerce;


public class Commande {

    private static int nbCommandes = 0; 

    private final int numero;          
    private Client client;             
    private Produit produit;
    private int quantite;

    

public Commande(Client client, Produit produit, int quantite) {
    if (client == null || produit == null) {
        throw new IllegalArgumentException(
            "Le client et le produit ne peuvent pas etre null."
        );
    }

    if (quantite <= 0) {
        throw new IllegalArgumentException(
            "La quantite doit etre superieure a 0."
        );
    }

    this.client = client;
    this.produit = produit;
    this.quantite = quantite;

    nbCommandes++;
    this.numero = nbCommandes;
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

