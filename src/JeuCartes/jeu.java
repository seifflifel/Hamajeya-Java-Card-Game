package JeuCartes;

import java.util.Scanner;

// Classe principale pour gérer la logique du jeu
public class jeu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialisation du jeu
        Paquet deck = new Paquet();
        deck.creerPaquetComplet();
        deck.melanger();

        Joueur joueur1 = new Joueur(deck); // initialisation de 3 paquets
        Joueur joueur2 = new Joueur(deck);// initialisation de 3 paquets

        Carte carteTable = deck.tirerCarte();
        System.out.println("Carte sur la table: ");
        System.out.println(carteTable.renderCard()); // affichage de la carte sur la table

        // Boucle principale du jeu
        while (joueur1.aDesCartes() && joueur2.aDesCartes()) {
            System.out.println("\n== Nouveau tour ==");
            System.out.println("Carte sur la table: ");
            System.out.println(carteTable.renderCard());

            System.out.println("\nJoueur 1 et Joueur 2, vos cartes visibles :");
            String[] joueur1Lignes = joueur1.afficherPremieresCartes();
            String[] joueur2Lignes = joueur2.afficherPremieresCartes();

            for (int i = 0; i < joueur1Lignes.length; i++) {
                System.out.println(joueur1Lignes[i] + "    ||    " + joueur2Lignes[i]); // affichage cartes des joueurs 
            }

            // Vérifier si les deux joueurs ne peuvent pas jouer
            boolean joueur1PeutJouer = joueur1.peutJouer(carteTable);
            boolean joueur2PeutJouer = joueur2.peutJouer(carteTable);

            if (!joueur1PeutJouer && !joueur2PeutJouer) {
                // Cas de blocage 
                System.out.println("Aucun joueur ne peut jouer. Une nouvelle carte est tirée.");
                carteTable = deck.tirerCarte();
                if (carteTable == null) {
                    System.out.println("Le deck est vide. Match nul !");
                    break;
                }
                System.out.println("Nouvelle carte sur la table: ");
                System.out.println(carteTable.renderCard());
                continue;
            }

            System.out.println("Choisissez une carte à jouer (1, 2, 3 pour Joueur 1 ou 7, 8, 9 pour Joueur 2):");
            int choix = scanner.nextInt();

            Carte carteJouee = null;

            if (choix >= 1 && choix <= 3) {
                carteJouee = joueur1.choisirCarte(choix - 1);
                if (carteJouee != null && carteJouee.estValidePourJouer(carteTable)) {
                    carteTable = joueur1.jouerCarte(choix - 1);
                    System.out.println("Joueur 1 a joué: ");
                    System.out.println(carteTable.renderCard());
                } else {
                    System.out.println("Carte invalide ou paquet vide pour Joueur 1.");
                }
            } else if (choix >= 7 && choix <= 9) {
                carteJouee = joueur2.choisirCarte(choix - 7);
                if (carteJouee != null && carteJouee.estValidePourJouer(carteTable)) {
                    carteTable = joueur2.jouerCarte(choix - 7);
                    System.out.println("Joueur 2 a joué: ");
                    System.out.println(carteTable.renderCard());
                } else {
                    System.out.println("Carte invalide ou paquet vide pour Joueur 2.");
                }
            } else {
                System.out.println("Choix invalide. Aucun joueur ne joue.");
            }

            if (!joueur1.aDesCartes() || !joueur2.aDesCartes()) {
                break;
            }
        }

        // Affichage du résultat
        if (!joueur1.aDesCartes()) {
            System.out.println("Joueur 1 a gagné !");
        } else if (!joueur2.aDesCartes()) {
            System.out.println("Joueur 2 a gagné !");
        } else {
            System.out.println("Égalité !");
        }

        scanner.close();
    }
}
