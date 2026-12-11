/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;

import java.util.ArrayList;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Evaluateur;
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

    public static void main(String[] args) {
        // Liste de démonstration (au jalon 4, elle passera dans Partie)
        Combinaison secret = new Combinaison("RBRV");
        ArrayList<Essai> essais = new ArrayList<>();
        String[] propositions = {"JJOO", "RRRR", "BRRR"};
        for (String code : propositions) {
            Combinaison proposition = new Combinaison(code);
            Resultat resultat = Evaluateur.evaluer(secret, proposition);
            essais.add(new Essai(proposition, resultat));
        }

        // Test : relire la deuxième ligne
        Essai deuxieme = essais.get(1);
        System.out.println("Deuxieme ligne : " + deuxieme.getProposition().getCode()
                + " / " + deuxieme.getResultat().getBienPlaces()
                + " / " + deuxieme.getResultat().getMalPlaces());
        System.out.println();

        // Afficher les 10 lignes du plateau
        System.out.println("Essai\tProposition\tBP\tMP");
        for (int i = 0; i < 10; i++) {
            if (i < essais.size()) {
                afficherLigne(i + 1, essais.get(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }
}
