
package src.gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class MenuPrincipal extends JFrame implements ActionListener {

    private static final long serialVersionUID = 2591453837113855452L;

    // Sous-fenêtre actuellement affichée.
    protected JInternalFrame myJInternalFrame;

    protected JDesktopPane desktopPane;
    protected JMenuBar mbar;
    protected JMenu mMedecins;
    protected JMenu mMedicaments;
    protected JMenu mVisiteurs;

    JMenu mVisites;

    public MenuPrincipal() {

        // Création du bureau qui contiendra les sous-fenêtres.
        myJInternalFrame = null;

        desktopPane = new JDesktopPane();
        desktopPane.setBackground(Color.gray);

        JPanel contentPane = (JPanel) this.getContentPane();
        contentPane.add(desktopPane, BorderLayout.CENTER);

        setTitle("GSB");
        setSize(1000, 800);

        // Création de la barre de menus.
        mbar = new JMenuBar();

        // Menu Médecins.
        mMedecins = new JMenu("Medecins");

        JMenuItem mC1 = new JMenuItem("Consultation Medecin");
        mC1.addActionListener(this);
        mMedecins.add(mC1);

        JMenuItem mC2 = new JMenuItem("Liste Medecins");
        mC2.addActionListener(this);
        mMedecins.add(mC2);

        // Menu Médicaments.
        mMedicaments = new JMenu("Medicaments");

        JMenuItem mE1 = new JMenuItem("Liste Medicament");
        mE1.addActionListener(this);
        mMedicaments.add(mE1);

        JMenuItem mE2 = new JMenuItem("Ajout Medicaments");
        mE2.addActionListener(this);
        mMedicaments.add(mE2);

        JMenuItem mE3 = new JMenuItem("Medicaments famille");
        mE3.addActionListener(this);
        mMedicaments.add(mE3);

        // Menu Visiteurs.
        mVisiteurs = new JMenu("Visiteur");

        JMenuItem mV1 = new JMenuItem("Liste Visiteur");
        mV1.addActionListener(this);
        mVisiteurs.add(mV1);

        JMenuItem mV2 = new JMenuItem("Ajout Visiteur");
        mV2.addActionListener(this);
        mVisiteurs.add(mV2);

        // Menu Visites.
        mVisites = new JMenu("Visites");

//        JMenuItem mA1 = new JMenuItem("Liste Visite");
//        mA1.addActionListener(this);
//        mVisites.add(mA1);
//
//        JMenuItem mA2 = new JMenuItem("Ajout Visite");
//        mA2.addActionListener(this);
//        mVisites.add(mA2);

        // Ajout des menus à la barre.
        mbar.add(mMedecins);
        mbar.add(mMedicaments);
        mbar.add(mVisiteurs);
//       mbar.add(mVisites);

        setJMenuBar(mbar);

        // Affichage de la fenêtre principale.
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {

        if (evt.getSource() instanceof JMenuItem) {

            String choixOption = evt.getActionCommand();

            if (choixOption.equals("Consultation Medecin")) {

                ouvrirFenetre(new JIFMedecinCons());

            } else if (choixOption.equals("Liste Medecins")) {

                ouvrirFenetre(new JIFMedecinListeDic(this));

            } else if (choixOption.equals("Liste Medicament")) {

                ouvrirFenetre(new JIFMediacamentsListeDic(this));

            } else if (choixOption.equals("Ajout Medicaments")) {

                ouvrirFenetre(new JIFMedicamentsAjt());

            } else if (choixOption.equals("Medicaments famille")) {

                ouvrirFenetre(new JIFMedicamentsFam());

            } else if (choixOption.equals("Liste Visiteur")) {

                ouvrirFenetre(new JIFVisiteurListeDic(this));

            } else if (choixOption.equals("Ajout Visiteur")) {

                ouvrirFenetre(new JIFVisiteurAjt());
            }
        }
    }

    /*
     * Cette méthode permet d'ouvrir une seule sous-fenêtre à la fois.
     */
    public void ouvrirFenetre(JInternalFrame uneFenetre) {

        // Fermeture de l'ancienne sous-fenêtre si elle existe.
        if (myJInternalFrame != null) {
            myJInternalFrame.dispose();
        }

        // Mémorisation de la nouvelle sous-fenêtre.
        myJInternalFrame = uneFenetre;

        // Configuration de la fenêtre.
        myJInternalFrame.setResizable(true);
        myJInternalFrame.setMaximizable(true);
        myJInternalFrame.setClosable(true);
        myJInternalFrame.setSize(680, 580);

        // Ajout au bureau AVANT l'affichage.
        desktopPane.add(myJInternalFrame);

        // Affichage de la fenêtre.
        myJInternalFrame.setVisible(true);

        // Mise au premier plan.
        myJInternalFrame.toFront();

        // Sélection de la fenêtre pour lui donner le focus.
        try {

            myJInternalFrame.setSelected(true);

        } catch (java.beans.PropertyVetoException e) {

            e.printStackTrace();
        }

        // Actualisation du bureau.
        desktopPane.revalidate();
        desktopPane.repaint();
    }
}
