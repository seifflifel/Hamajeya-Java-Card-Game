package JeuCartes;

//Classe abstraite représentant un paquet de cartes
abstract class PaquetAbstrait {
    public abstract void ajouterCarte(Carte carte);
    public abstract Carte tirerCarte();
    public abstract Carte voirPremiereCarte();
    public abstract boolean estVide();
}
