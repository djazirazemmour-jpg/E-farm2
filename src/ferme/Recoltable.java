package ferme;

import ecommerce.Produit;

// Interface : tout ce qui peut etre recolte donne un produit
public interface Recoltable {
    Produit recolter();
}