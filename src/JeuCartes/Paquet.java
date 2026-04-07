package JeuCartes;

import java.util.Random;

// Classe concrète pour gérer un paquet de cartes
class Paquet extends PaquetAbstrait {
    private Carte[] cartes; // Tableau pour stocker les cartes
    private int nCartes; // Nombre de cartes dans le paquet

    public Paquet() {
        cartes = new Carte[52];
        nCartes = 0;
    }

    // Crée un paquet complet avec toutes les cartes
    public void creerPaquetComplet() {
        String[] couleurs = {"Coeur", "Carreau", "Trèfle", "Pique"};
        for (String couleur : couleurs) {
            for (int rang = 1; rang <= 13; rang++) {
                cartes[nCartes++] = new Carte(rang, couleur);
            }
        }
    }

    // Mélange les cartes dans le paquet
    public void melanger() {
        Random random = new Random();
        for (int i = 0; i < nCartes; i++) {
            int j = random.nextInt(nCartes);
            Carte temp = cartes[i];
            cartes[i] = cartes[j];
            cartes[j] = temp;
        }
    }

    @Override
    public Carte tirerCarte() {
        if (nCartes > 0) {
            return cartes[--nCartes];
        }
        return null;
    }

    @Override
    public boolean estVide() {
        return nCartes == 0;
    }

    @Override
    public void ajouterCarte(Carte carte) {
        if (nCartes < cartes.length) {
            cartes[nCartes++] = carte;
        }
    }

    @Override
    public Carte voirPremiereCarte() {
        if (nCartes > 0) {
            return cartes[nCartes - 1];
        }
        return null;
    }
}
