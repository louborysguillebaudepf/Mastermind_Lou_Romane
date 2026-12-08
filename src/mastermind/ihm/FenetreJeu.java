/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;

import java.awt.*;
import javax.swing.*;
import mastermind.modele.*;

public class FenetreJeu extends JFrame {

    // ----- Couleurs du thème -----
    public static final Color NUIT = new Color(25, 25, 50);     // fond de la fenêtre
    public static final Color BOIS = new Color(120, 70, 35);    // fond du plateau
    public static final Color OR = new Color(240, 195, 80);     // titres
    public static final Color CREME = new Color(250, 240, 215); // textes

    // ----- Composants de la fenêtre (mêmes noms que dans le sujet) -----
    private JPanel zonePlateau;
    private JPanel zoneCouleurs;
    private JPanel zoneBrouillon;
    private JLabel lblEtat;
    private JLabel lblSecret;
    private JButton btnRetirer;
    private JButton btnValider;
    private JButton btnRejouer;
    private JButton btnAide;

    // ----- Données du jeu -----
    private final boolean demonstration;
    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];

    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        construireComposants();
        nouvellePartie();
        pack();
        setLocationRelativeTo(null);
    }

    // =====================================================
    // Création des zones de la fenêtre
    // =====================================================
    private void initComponents() {
        setTitle("Mastermind");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panneau principal : fond bleu nuit
        JPanel fond = new JPanel(new BorderLayout(15, 15));
        fond.setBackground(NUIT);
        fond.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(fond);

        // En haut : le titre
        JLabel titre = new JLabel("MASTERMIND", SwingConstants.CENTER);
        titre.setFont(new Font("Serif", Font.BOLD, 40));
        titre.setForeground(OR);
        fond.add(titre, BorderLayout.NORTH);

        // À gauche : le plateau, en "bois" avec un cadre doré
        zonePlateau = new JPanel();
        zonePlateau.setBackground(BOIS);
        zonePlateau.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(OR, 3),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        fond.add(zonePlateau, BorderLayout.CENTER);

        // À droite : 4 blocs empilés
        JPanel droite = new JPanel(new GridLayout(4, 1, 0, 12));
        droite.setOpaque(false);

        // Bloc 1 : état de la partie et secret
        lblEtat = new JLabel("Essai 1 sur 10");
        lblEtat.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblEtat.setForeground(CREME);
        lblSecret = new JLabel("Secret : ????");
        lblSecret.setFont(new Font("Monospaced", Font.BOLD, 18));
        lblSecret.setForeground(OR);
        JPanel blocEtat = new JPanel(new GridLayout(2, 1));
        blocEtat.setOpaque(false);
        blocEtat.add(lblEtat);
        blocEtat.add(lblSecret);
        droite.add(blocEtat);

        // Bloc 2 : les six boutons de couleur
        zoneCouleurs = new JPanel();
        zoneCouleurs.setOpaque(false);
        droite.add(creerBloc("Couleurs", zoneCouleurs));

        // Bloc 3 : le brouillon
        zoneBrouillon = new JPanel();
        zoneBrouillon.setOpaque(false);
        droite.add(creerBloc("Proposition en préparation", zoneBrouillon));

        // Bloc 4 : les boutons de commande
        btnRetirer = creerBouton("Retirer le dernier", new Color(130, 90, 180));
        btnValider = creerBouton("Valider", new Color(40, 150, 90));
        btnRejouer = creerBouton("Rejouer", new Color(220, 120, 40));
        btnAide = creerBouton("Aide", new Color(70, 90, 160));
        btnRetirer.addActionListener(e -> retirer());
        btnValider.addActionListener(e -> valider());
        btnRejouer.addActionListener(e -> nouvellePartie());
        btnAide.addActionListener(e -> afficherAide());
        JPanel blocCommandes = new JPanel(new GridLayout(2, 2, 8, 8));
        blocCommandes.setOpaque(false);
        blocCommandes.add(btnRetirer);
        blocCommandes.add(btnValider);
        blocCommandes.add(btnAide);
        blocCommandes.add(btnRejouer);
        droite.add(blocCommandes);

        fond.add(droite, BorderLayout.EAST);
    }

    // Un bloc = un titre doré au-dessus d'une zone
    private JPanel creerBloc(String texte, JPanel contenu) {
        JLabel titre = new JLabel(texte);
        titre.setFont(new Font("SansSerif", Font.BOLD, 13));
        titre.setForeground(OR);
        JPanel bloc = new JPanel(new BorderLayout(0, 6));
        bloc.setOpaque(false);
        bloc.add(titre, BorderLayout.NORTH);
        bloc.add(contenu, BorderLayout.CENTER);
        return bloc;
    }

    // Un bouton de commande avec une couleur de fond
    private JButton creerBouton(String texte, Color couleur) {
        JButton bouton = new JButton(texte);
        bouton.setBackground(couleur);
        bouton.setForeground(Color.WHITE);
        bouton.setFont(new Font("SansSerif", Font.BOLD, 13));
        bouton.setFocusPainted(false);
        return bouton;
    }

    // =====================================================
    // Plateau, brouillon et boutons de couleur (étape 4)
    // =====================================================
    private void construireComposants() {
        // Plateau : 1 ligne d'en-tête + 10 lignes
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 6));
        JPanel entete = new JPanel(new GridLayout(1, 7, 6, 0));
        entete.setOpaque(false);
        for (String titre : new String[]{"Essai", "P1", "P2", "P3", "P4", "BP", "MP"}) {
            JLabel l = new JLabel(titre, SwingConstants.CENTER);
            l.setForeground(OR);
            l.setFont(new Font("SansSerif", Font.BOLD, 13));
            entete.add(l);
        }
        zonePlateau.add(entete);
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        // Brouillon : 4 cases
        zoneBrouillon.setLayout(new GridLayout(1, 4, 6, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        // Boutons de couleur : 2 rangées de 3
        zoneCouleurs.setLayout(new GridLayout(2, 3, 6, 6));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setFont(new Font("SansSerif", Font.BOLD, 16));
            bouton.setFocusPainted(false);
            bouton.addActionListener(e -> ajouter(code));
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }

    // =====================================================
    // Relire le modèle et mettre à jour l'affichage (étape 5)
    // =====================================================
    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();

        // Les 10 lignes du plateau
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(i < n ? partie.getEssai(i) : null);
        }
        // Les 4 cases du brouillon
        for (int i = 0; i < apercu.length; i++) {
            String code = i < brouillon.length() ? brouillon.substring(i, i + 1) : "";
            apercu[i].afficher(code);
        }
        // Boutons actifs ou non
        for (JButton bouton : boutonsCouleur) {
            bouton.setEnabled(!fini && brouillon.length() < 4);
        }
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);

        // Textes
        lblSecret.setText("Secret : " + partie.getSecretRevele());
        if (!fini) {
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
            lblEtat.setForeground(CREME);
        } else if ("gagnee".equals(partie.getEtat())) {
            lblEtat.setText("Victoire en " + n + " essai(s)");
            lblEtat.setForeground(new Color(110, 230, 140)); // vert
        } else {
            lblEtat.setText("Perdu en " + n + " essais");
            lblEtat.setForeground(new Color(255, 110, 110)); // rouge
        }
    }

    // =====================================================
    // Actions des boutons (étape 6)
    // =====================================================
    private void ajouter(String code) {
        if (partie.estTerminee() || brouillon.length() >= 4) return;
        brouillon.append(code);
        actualiser();
    }

    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) return;
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    private void valider() {
        if (partie.proposer(brouillon.toString())) brouillon.setLength(0);
        actualiser();
    }

    private void nouvellePartie() {
        Combinaison secret = demonstration ? new Combinaison("RBRV")
                : Combinaison.tirer(new java.util.Random());
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }

    // Boîte d'aide (enrichissement proposé à la fin du sujet)
    private void afficherAide() {
        JOptionPane.showMessageDialog(this,
                "BP = bonne couleur à la bonne place.\n"
                + "MP = bonne couleur, mais à une autre place.\n\n"
                + "Exemple : secret R B R V, proposition B R R R\n"
                + "-> le R en 3e position est bien placé : 1 BP\n"
                + "-> le B et un seul des deux autres R sont mal placés : 2 MP\n\n"
                + "Vous avez 10 essais.",
                "Aide", JOptionPane.INFORMATION_MESSAGE);
    }
}