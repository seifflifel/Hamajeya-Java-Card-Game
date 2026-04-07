package JeuCartes;

// Classe représentant un joueur avec 3 paquets de cartes
class Joueur {
    private Paquet[] paquets;

    public Joueur(Paquet deck) {
        paquets = new Paquet[3];
        for (int i = 0; i < 3; i++) {
            paquets[i] = new Paquet();
            for (int j = 0; j < 4; j++) {
                Carte carte = deck.tirerCarte();
                if (carte != null) {
                    paquets[i].ajouterCarte(carte);
                }
            }
        }
    }

    public Carte jouerCarte(int indexPaquet) {
        if (indexPaquet >= 0 && indexPaquet < 3 && !paquets[indexPaquet].estVide()) {
            return paquets[indexPaquet].tirerCarte();
        }
        return null;
    }
    public boolean peutJouer(Carte carteTable) {
        for (Paquet paquet : paquets) {
            Carte premiereCarte = paquet.voirPremiereCarte();
            if (premiereCarte != null && premiereCarte.estValidePourJouer(carteTable)) {
                return true;
            }
        }
        return false;
    }


    public boolean aDesCartes() {
        for (Paquet paquet : paquets) {
            if (!paquet.estVide()) {
                return true;
            }
        }
        return false;
    }

    public String[] afficherPremieresCartes() {
        String[] lignes = {"", "", "", "", ""};

        for (int i = 0; i < 3; i++) {
            Carte premiereCarte = paquets[i].voirPremiereCarte();
            if (premiereCarte != null) {
                String[] carteAscii = premiereCarte.renderCard().split("\n");
                for (int j = 0; j < lignes.length; j++) {
                    lignes[j] += carteAscii[j] + "   ";
                }
            } else {
                for (int j = 0; j < lignes.length; j++) {
                    lignes[j] += "           ";
                }
            }
        }

        return lignes;
    }

    public Carte choisirCarte(int indexPaquet) {
        if (indexPaquet >= 0 && indexPaquet < 3 && !paquets[indexPaquet].estVide()) {
            return paquets[indexPaquet].voirPremiereCarte();
        }
        return null;
    }
}
