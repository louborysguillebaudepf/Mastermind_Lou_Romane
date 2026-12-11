/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;

public class Verification {

    public static void main(String[] args) {

        // sert à repérer les couleurs autorisées
        System.out.println("--- Test 1 : couleurs autorisees ---");
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        // sert à accepter ou refuser
        System.out.println("--- Test 2 : estValide ---");
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R?RV"));
        System.out.println(Combinaison.estValide(""));

        // permet de lire les positions
        System.out.println("--- Test 3 : positions ---");
        String code = Combinaison.normaliser("r b r v");
        Combinaison c = new Combinaison(code);
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        // sert à reproduire un tirage
        System.out.println("--- Test 4 : tirage reproductible ---");
        Random hasard1 = new Random(12);
        Random hasard2 = new Random(12);
        Combinaison t1 = Combinaison.tirer(hasard1);
        Combinaison t2 = Combinaison.tirer(hasard2);
        System.out.println(t1.getCode().equals(t2.getCode()));
        System.out.println(Combinaison.estValide(t1.getCode()));
    }
}