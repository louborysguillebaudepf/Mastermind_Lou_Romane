/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;
import mastermind.modele.Resultat;

public class MainConsole {

    // Affiche une ligne du plateau. Si essai vaut null : ligne vide.
    public static void afficherLigne(int numero, Essai essai) {
        if (essai == null) {
            System.out.println(numero + "\t. . . .\t\t-\t-");
        } else {
            Combinaison p = essai.getProposition();
            Resultat r = essai.getResultat();
            System.out.println(numero + "\t"
                    + p.couleurA(0) + " " + p.couleurA(1) + " "
                    + p.couleurA(2) + " " + p.couleurA(3) + "\t\t"
                    + r.getBienPlaces() + "\t" + r.getMalPlaces());
        }
    }

    // Affiche les 10 lignes du plateau
    public static void afficherPlateau(Partie partie) {
        System.out.println("Essai\tProposition\tBP\tMP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }

    public static void main(String[] args) {
        // Choix du secret : RBRV en mode démo, sinon tirage au hasard
        Combinaison secret;
        if (args.length > 0 && args[0].equals("-demo")) {
            secret = new Combinaison("RBRV");
        } else {
            secret = Combinaison.tirer(new Random());
        }

        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        while (true) {
            // 1. Afficher le plateau complet
            System.out.println();
            afficherPlateau(partie);
            System.out.println("Essais utilises : " + partie.getNombreEssais()
                    + " / " + Partie.MAX_ESSAIS);

            // 2. Fin de partie ?
            if (partie.estTerminee()) {
                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Bravo ! Vous avez gagné en "
                            + partie.getNombreEssais() + " essais.");
                } else {
                    System.out.println("Perdu ! Vous avez utilisé vos 10 essais.");
                }
                System.out.println("Le secret était : " + partie.getSecretRevele());
                break;
            }

            // 3. Demander une proposition
            System.out.println("Couleurs : R, B, V, J, O, M");
            System.out.print("Votre proposition (4 couleurs) : ");
            if (!clavier.hasNextLine()) {
                System.out.println("Fin de la saisie.");
                break;
            }
            String saisie = clavier.nextLine();

            // 4. Proposer à la partie
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }

        clavier.close();
    }
}