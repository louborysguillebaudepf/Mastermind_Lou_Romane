/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

public class Verification {

    public static void main(String[] args) {

        // ===== Test 1 : protéger le compteur et le secret =====
        System.out.println("--- Test 1 ---");
        Partie p1 = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + p1.getSecretRevele());
        System.out.println(p1.proposer("XYZ") + " / " + p1.getNombreEssais());
        System.out.println(p1.proposer("b r r r") + " / " + p1.getNombreEssais());
        Essai e = p1.getEssai(0);
        System.out.println(e.getProposition().getCode() + " / "
                + e.getResultat().getBienPlaces() + " / "
                + e.getResultat().getMalPlaces());

        // ===== Test 2 : gagner au dixième essai =====
        System.out.println("--- Test 2 ---");
        Partie p2 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            p2.proposer("JJOO");
        }
        p2.proposer("RBRV");
        System.out.println(p2.getEtat() + " / " + p2.getNombreEssais()
                + " / " + p2.getSecretRevele());
        System.out.println("Essai en plus : " + p2.proposer("JJOO")
                + " / taille " + p2.getNombreEssais());
        Essai derniere = p2.getEssai(9);
        System.out.println("Derniere ligne : " + derniere.getResultat().getBienPlaces()
                + " BP, " + derniere.getResultat().getMalPlaces() + " MP");

        // ===== Test 3 : épuiser les essais =====
        System.out.println("--- Test 3 ---");
        Partie p3 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            p3.proposer("JJOO");
        }
        System.out.println(p3.getEtat() + " / " + p3.getNombreEssais()
                + " / " + p3.getSecretRevele());
        Essai premier = p3.getEssai(0);
        Essai dixieme = p3.getEssai(9);
        System.out.println(premier.getProposition().getCode() + " ("
                + premier.getResultat().getBienPlaces() + ","
                + premier.getResultat().getMalPlaces() + ")");
        System.out.println(dixieme.getProposition().getCode() + " ("
                + dixieme.getResultat().getBienPlaces() + ","
                + dixieme.getResultat().getMalPlaces() + ")");
    }
}