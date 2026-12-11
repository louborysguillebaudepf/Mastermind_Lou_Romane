/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;

import java.awt.*;
import javax.swing.*;

// Une case qui affiche un pion : une lettre sur un fond coloré
public class PionGraphique extends JLabel {

    public PionGraphique() {
        super("", SwingConstants.CENTER);
        setOpaque(true);
        setPreferredSize(new Dimension(42, 32));
        setFont(new Font("SansSerif", Font.BOLD, 14));
        setBorder(BorderFactory.createLineBorder(new Color(60, 35, 20), 2));
        afficher("");
    }

    // Couleur de fond de chaque pion
    public static Color fond(String code) {
        switch (code) {
            case "R": return new Color(220, 50, 60);
            case "B": return new Color(45, 110, 220);
            case "V": return new Color(40, 170, 100);
            case "J": return new Color(255, 210, 50);
            case "O": return new Color(255, 140, 40);
            case "M": return new Color(150, 80, 200);
            default:  return new Color(90, 55, 30); // case vide : couleur du bois
        }
    }

    // Couleur de la lettre (noire sur jaune et orange, blanche sinon)
    public static Color encre(String code) {
        if ("J".equals(code) || "O".equals(code)) {
            return Color.BLACK;
        }
        return Color.WHITE;
    }

    // Affiche un pion (ou une case vide si code vaut "")
    public void afficher(String code) {
        setText(code.isEmpty() ? "." : code);
        setForeground(encre(code));
        setBackground(fond(code));
    }
}