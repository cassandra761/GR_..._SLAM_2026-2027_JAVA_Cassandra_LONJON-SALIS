
package src.gsb.vue;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class JIFMedicamentsFam extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JTextField JTcodeFamille;
    private JButton rechercher;
    private JButton fermer;

    private JTable tableau;
    private DefaultTableModel modele;

    public JIFMedicamentsFam() {

        super("Médicaments par famille", true, true, true, true);

        JPanel pPrincipal = new JPanel(new BorderLayout(5, 5));

        // Panneau de recherche
        JPanel pRecherche = new JPanel(new FlowLayout());

        pRecherche.add(new JLabel("Code famille :"));

        JTcodeFamille = new JTextField(15);
        pRecherche.add(JTcodeFamille);

        rechercher = new JButton("Rechercher");
        pRecherche.add(rechercher);

        rechercher.addActionListener(this);

        // Création du tableau
        String[] colonnes = {
            "Dépôt légal",
            "Nom commercial",
            "Composition",
            "Effets",
            "Contre-indication"
        };

        modele = new DefaultTableModel(colonnes, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableau = new JTable(modele);

        JScrollPane scroll = new JScrollPane(tableau);

        // Bouton fermer
        JPanel pBoutons = new JPanel();

        fermer = new JButton("Fermer");
        fermer.addActionListener(this);

        pBoutons.add(fermer);

        // Organisation de la fenêtre
        pPrincipal.add(pRecherche, BorderLayout.NORTH);
        pPrincipal.add(scroll, BorderLayout.CENTER);
        pPrincipal.add(pBoutons, BorderLayout.SOUTH);

        getContentPane().add(pPrincipal);

        pack();
        setSize(850, 400);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {

        if (evt.getSource() == rechercher) {

            String codefamille = JTcodeFamille.getText().trim();

            if (codefamille.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Veuillez saisir un code famille."
                );
                return;
            }

            // Vider le tableau avant la nouvelle recherche
            modele.setRowCount(0);

            // Récupérer les médicaments de la famille
            ArrayList<Medicaments> liste =
                MedicamentsDao.retournerMedicamentsParFamille(codefamille);

            if (liste.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Aucun médicament trouvé pour cette famille."
                );
            } else {

                // Ajouter les médicaments dans le tableau
                for (Medicaments med : liste) {

                    Object[] ligne = {
                        med.getDepotlegal(),
                        med.getNomcommerciale(),
                        med.getComposition(),
                        med.getEffets(),
                        med.getContreindication()
                    };

                    modele.addRow(ligne);
                }
            }
        }

        if (evt.getSource() == fermer) {
            dispose();
        }
    }
}
