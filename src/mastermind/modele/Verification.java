/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

public class Verification {

    // Affiche le résultat de l'évaluation d'un secret et d'une proposition
    public static void tester(String secret, String proposition) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(proposition));
        System.out.println(secret + " / " + proposition + " -> "
                + r.getBienPlaces() + " BP / " + r.getMalPlaces() + " MP");
    }

    public static void main(String[] args) {

        // Test : un seul bleu disponible
        System.out.println("--- Un seul bleu disponible ---");
        tester("RBVJ", "BBOO");
        tester("RBVJ", "OBOO");

        // Test : tous présents, tous déplacés
        System.out.println("--- Tous presents, tous deplaces ---");
        tester("RBRV", "BRVR");

        // Série de régression
        System.out.println("--- Serie de regression ---");
        tester("RBRV", "RBRV"); // 4 0
        tester("RBRV", "JJOO"); // 0 0
        tester("RBRV", "RRRR"); // 2 0
        tester("RBRV", "BRRR"); // 1 2
        tester("RBRV", "BRVR"); // 0 4
        tester("RBVJ", "BBOO"); // 1 0
        tester("RRBB", "BBRR"); // 0 4
        tester("RRRR", "RBBB"); // 1 0
        tester("RBVJ", "RBVM"); // 3 0

        // Test : enchaîner les appels
        System.out.println("--- Enchainer les appels ---");
        tester("RBRV", "BRRR");
        tester("RBRV", "JJOO");
        tester("RBRV", "BRRR");
    }
}