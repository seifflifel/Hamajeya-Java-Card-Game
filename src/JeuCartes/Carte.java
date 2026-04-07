package JeuCartes;

// Classe représentant une carte avec un rang et une couleur
class Carte implements Jouable {
    private int rang; // 1 pour As, 2-10, 11 pour Valet, 12 pour Dame, 13 pour Roi
    private String couleur; // "Coeur", "Carreau", "Trèfle", "Pique"

    public Carte(int rang, String couleur) {
        this.rang = rang;
        this.couleur = couleur;
    }

    public int getRang() {
        return rang;
    }

    public String getCouleur() {
        return couleur;
    }


    // Vérifie si la carte peut être jouée sur une autre carte (différence de 1 ou Roi/As)
    public boolean estValidePourJouer(Carte autreCarte) {
        int diff = Math.abs(this.rang - autreCarte.getRang());
        return diff == 1 || (this.rang == 1 && autreCarte.getRang() == 13) || (this.rang == 13 && autreCarte.getRang() == 1);
    }

    // Représentation ASCII de la carte
    public String renderCard() {
        String nomRang;
        switch (rang) {
            case 1: nomRang = "A"; break;
            case 11: nomRang = "J"; break;
            case 12: nomRang = "Q"; break;
            case 13: nomRang = "K"; break;
            default: nomRang = String.valueOf(rang);
        }

        String suitSymbol;
        switch (couleur) {
            case "Coeur": suitSymbol = "♥"; break;
            case "Carreau": suitSymbol = "♦"; break;
            case "Trèfle": suitSymbol = "♣"; break;
            case "Pique": suitSymbol = "♠"; break;
            default: suitSymbol = " ";
        }

        return "+---------+\n" +
               "| " + String.format("%-2s", nomRang) + "      |\n" +
               "|         |\n" +
               "|    " + suitSymbol + "    |\n" +
               "|         |\n" +
               "|      " + String.format("%-2s", nomRang) + " |\n" +
               "+---------+";
    }
}
