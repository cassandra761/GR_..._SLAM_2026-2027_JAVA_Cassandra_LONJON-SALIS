
package src.gsb.vue;

import src.gsb.modele.Visiteur;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class JIFVisiteur extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    protected JPanel p;
    protected JPanel pTexte;
    protected JPanel pBoutons;

    protected JLabel JLmatricule;
    protected JLabel Jlnom;
    protected JLabel JLprenom;
    protected JLabel JLadresse;
    protected JLabel JLtelephone;
    protected JLabel JLdateEntree;
    protected JLabel JLprime;
    protected JLabel JLcodeUnite;
    protected JLabel JLnomUnite;

    protected JTextField JTmatricule;
    protected JTextField JTnom;
    protected JTextField JTprenom;
    protected JTextField JTadresse;
    protected JTextField JTtelephone;
    protected JTextField JTdateEntree;
    protected JTextField JTprime;
    protected JTextField JTcodeUnite;
    protected JTextField JTnomUnite;

    public JIFVisiteur() {

        super("Fiche Visiteur", true, true, true, true);

        p = new JPanel(new BorderLayout(10, 10));
        pTexte = new JPanel(new GridLayout(9, 2, 5, 5));
        pBoutons = new JPanel();

        JLmatricule = new JLabel("Matricule");
        Jlnom = new JLabel("Nom");
        JLprenom = new JLabel("Prénom");
        JLadresse = new JLabel("Adresse");
        JLtelephone = new JLabel("Téléphone");
        JLdateEntree = new JLabel("Date d'entrée");
        JLprime = new JLabel("Prime");
        JLcodeUnite = new JLabel("Code unité");
        JLnomUnite = new JLabel("Nom unité");

        JTmatricule = new JTextField(20);
        JTnom = new JTextField(20);
        JTprenom = new JTextField(20);
        JTadresse = new JTextField(20);
        JTtelephone = new JTextField(20);
        JTdateEntree = new JTextField(20);
        JTprime = new JTextField(20);
        JTcodeUnite = new JTextField(20);
        JTnomUnite = new JTextField(20);

        pTexte.add(JLmatricule);
        pTexte.add(JTmatricule);

        pTexte.add(Jlnom);
        pTexte.add(JTnom);

        pTexte.add(JLprenom);
        pTexte.add(JTprenom);

        pTexte.add(JLadresse);
        pTexte.add(JTadresse);

        pTexte.add(JLtelephone);
        pTexte.add(JTtelephone);

        pTexte.add(JLdateEntree);
        pTexte.add(JTdateEntree);

        pTexte.add(JLprime);
        pTexte.add(JTprime);

        pTexte.add(JLcodeUnite);
        pTexte.add(JTcodeUnite);

        pTexte.add(JLnomUnite);
        pTexte.add(JTnomUnite);

        p.add(pTexte, BorderLayout.CENTER);
        p.add(pBoutons, BorderLayout.SOUTH);

        getContentPane().add(p);

        pack();
    }

    public void remplirText(Visiteur unVisiteur) {

        if (unVisiteur == null) {
            return;
        }

        JTmatricule.setText(unVisiteur.getMatricule());
        JTnom.setText(unVisiteur.getNom());
        JTprenom.setText(unVisiteur.getPrenom());
        JTadresse.setText(unVisiteur.getAdresse());
        JTtelephone.setText(unVisiteur.getTelephone());
        JTdateEntree.setText(unVisiteur.getDateEntree());
        JTprime.setText(String.valueOf(unVisiteur.getPrime()));
        JTcodeUnite.setText(unVisiteur.getCodeUnite());
        JTnomUnite.setText(unVisiteur.getNomUnite());
    }

    public void viderText() {

        JTmatricule.setText("");
        JTnom.setText("");
        JTprenom.setText("");
        JTadresse.setText("");
        JTtelephone.setText("");
        JTdateEntree.setText("");
        JTprime.setText("");
        JTcodeUnite.setText("");
        JTnomUnite.setText("");
    }
}
