/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;

public class Combinaison {

    public static final String COULEURS = "RBVJOM";
    private final String code;

    public Combinaison(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public String couleurA(int position) {
        return code.substring(position, position + 1);
    }

    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase();
    }

    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            String lettre = s.substring(i, i + 1);
            if (COULEURS.indexOf(lettre) == -1) {
                return false;
            }
        }
        return true;
    }

    public static Combinaison tirer(Random hasard) {
        String code = "";
        for (int i = 0; i < 4; i++) {
            int position = hasard.nextInt(COULEURS.length()); // nombre entre 0 et 5
            code = code + COULEURS.charAt(position);
        }
        return new Combinaison(code);
    }
}
