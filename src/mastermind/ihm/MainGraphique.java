/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;

import javax.swing.UIManager;

public class MainGraphique {

    public static void main(String[] args) {
        // Style "Java" identique sur Mac et Windows (sinon, sur Mac,
        // les boutons ignorent les couleurs de fond qu'on leur donne)
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // si ça échoue, on garde le style par défaut
        }

        // Argument -demo : le secret est fixé à RBRV
        boolean demo = args.length > 0 && "-demo".equals(args[0]);
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}