/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

public class Essai {
    private final Combinaison proposition;
    private final Resultat resultat;

    public Essai(Combinaison proposition, Resultat resultat) {
        this.proposition = proposition;
        this.resultat = resultat;
    }

    public Combinaison getProposition() {
        return proposition;
    }

    public Resultat getResultat() {
        return resultat;
    }
}