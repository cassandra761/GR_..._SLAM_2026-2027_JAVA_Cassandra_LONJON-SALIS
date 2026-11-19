
package src.gsb.vue;

import src.gsb.modele.Medicaments;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class JIFMedicaments extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLdepot;
    protected JLabel JLnom;
    protected JLabel JLcomposition;
    protected JLabel JLeffet;
    protected JLabel JLcontreindication;
    protected JLabel JLprix;
    protected JLabel JLcodefam;
    protected JLabel JLlib;

    protected JTextField JTdepot;
    protected JTextField JTnom;
    protected JTextField JTcomposition;
    protected JTextField JTeffet;
    protected JTextField JTcontreindication;
    protected JTextField JTprix;
    protected JTextField JTcodefam;
    protected JTextField JTlib;

    protected JButton fermer;

    public JIFMedicaments() {

        super("Gestion des médicaments", true, true, true, true);

        // Panneau principal
        p = new JPanel(new BorderLayout());

        // Panneaux
        pBoutons = new JPanel();
        pTexte = new JPanel(new GridLayout(8, 2, 5, 5));

        // Création des labels
        JLdepot = new JLabel("Dépôt légal");
        JLnom = new JLabel("Nom");
        JLcomposition = new JLabel("Composition");
        JLeffet = new JLabel("Effet");
        JLcontreindication = new JLabel("Contre-indication");
        JLprix = new JLabel("Prix échantillon");
        JLcodefam = new JLabel("Code famille");
        JLlib = new JLabel("Libellé famille");

        // Création des champs de texte
        JTdepot = new JTextField(20);
        JTnom = new JTextField(20);
        JTcomposition = new JTextField(20);
        JTeffet = new JTextField(20);
        JTcontreindication = new JTextField(20);
        JTprix = new JTextField(20);
        JTcodefam = new JTextField(20);
        JTlib = new JTextField(20);

        // Ajout des labels et champs
        pTexte.add(JLdepot);
        pTexte.add(JTdepot);

        pTexte.add(JLnom);
        pTexte.add(JTnom);

        pTexte.add(JLcomposition);
        pTexte.add(JTcomposition);

        pTexte.add(JLeffet);
        pTexte.add(JTeffet);

        pTexte.add(JLcontreindication);
        pTexte.add(JTcontreindication);

        pTexte.add(JLprix);
        pTexte.add(JTprix);

        pTexte.add(JLcodefam);
        pTexte.add(JTcodefam);

        pTexte.add(JLlib);
        pTexte.add(JTlib);

        // Création du bouton Fermer
        fermer = new JButton("Fermer");

        // Action du bouton : fermer la fenêtre
        fermer.addActionListener(e -> dispose());

        // Ajout du bouton
        pBoutons.add(fermer);

        // Mise en forme de la fenêtre
        p.add(pTexte, BorderLayout.CENTER);
        p.add(pBoutons, BorderLayout.SOUTH);

        Container contentPane = getContentPane();
        contentPane.add(p);

        pack();
    }

    // Méthode permettant de remplir les zones de texte
    public void remplirText(Medicaments unMedicaments) {

        JTdepot.setText(unMedicaments.getDepotlegal());
        JTnom.setText(unMedicaments.getNomcommerciale());
        JTcomposition.setText(unMedicaments.getComposition());
        JTeffet.setText(unMedicaments.getEffets());

        JTcontreindication.setText(
            unMedicaments.getContreindication()
        );

        JTprix.setText(
            unMedicaments.getPrixechantillon() != null
                ? unMedicaments.getPrixechantillon().toString()
                : ""
        );

        JTcodefam.setText(unMedicaments.getCodefamille());
        JTlib.setText(unMedicaments.getLibfamille());
    }

    // Méthode permettant de vider les zones de texte
    public void viderText() {

        JTdepot.setText("");
        JTnom.setText("");
        JTcomposition.setText("");
        JTeffet.setText("");
        JTcontreindication.setText("");
        JTprix.setText("");
        JTcodefam.setText("");
        JTlib.setText("");
    }
}
