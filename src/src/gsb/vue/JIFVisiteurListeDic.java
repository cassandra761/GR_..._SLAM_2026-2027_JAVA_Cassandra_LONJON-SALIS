
package src.gsb.vue;

import src.gsb.modele.Visiteur;
import src.gsb.modele.dao.VisiteurDao;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class JIFVisiteurListeDic extends javax.swing.JInternalFrame
        implements ActionListener {

    private static final long serialVersionUID = 1L;

    private HashMap<String, Visiteur> diccoVisiteur;
    private JTable table;
    private JTextField JTmatricule;
    private JButton JBafficherFiche;

    private MenuPrincipal fenetreContainer;

    public JIFVisiteurListeDic(MenuPrincipal fenetreContainer) {

        this.fenetreContainer = fenetreContainer;

        setTitle("Liste des visiteurs");
        setSize(600, 400);
        setClosable(true);
        setVisible(true);

        diccoVisiteur =
            VisiteurDao.retournerDictionnaireDesVisiteur();

        String[] entetes = {"Matricule", "Nom", "Prenom", "Ville"};

        DefaultTableModel modele = new DefaultTableModel(entetes, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (diccoVisiteur != null) {
            for (Visiteur unVisiteur : diccoVisiteur.values()) {

                String ville = "";

                if (unVisiteur.getLaLocalite() != null) {
                    ville = unVisiteur.getLaLocalite().getVille();
                }

                Object[] ligne = {
                    unVisiteur.getMatricule(),
                    unVisiteur.getNom(),
                    unVisiteur.getPrenom(),
                    ville
                };

                modele.addRow(ligne);
            }
        }

        table = new JTable(modele);
        add(new JScrollPane(table));

        // Sélection simple : remplir le champ avec le matricule
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int ligne = table.getSelectedRow();

                JTmatricule.setText(
                    table.getValueAt(ligne, 0).toString()
                );
            }
        });

        // Double-clic : ouvrir JIFVisiteurCons
        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2
                        && e.getButton() == MouseEvent.BUTTON1) {

                    int ligne = table.rowAtPoint(e.getPoint());

                    if (ligne != -1) {

                        String matricule =
                            table.getValueAt(ligne, 0).toString();

                        Visiteur unVisiteur =
                            diccoVisiteur.get(matricule);

                        if (unVisiteur != null) {
                            fenetreContainer.ouvrirFenetre(
                                new JIFVisiteurCons(unVisiteur)
                            );
                        }
                    }
                }
            }
        });

        JTmatricule = new JTextField(10);
        JBafficherFiche = new JButton("Afficher");

        JBafficherFiche.addActionListener(this);

        javax.swing.JPanel panneauBas = new javax.swing.JPanel();
        panneauBas.add(JTmatricule);
        panneauBas.add(JBafficherFiche);

        add(panneauBas, java.awt.BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == JBafficherFiche) {

            String matricule = JTmatricule.getText();

            Visiteur unVisiteur = diccoVisiteur.get(matricule);

            if (unVisiteur != null) {
                fenetreContainer.ouvrirFenetre(
                    new JIFVisiteurFiche(unVisiteur)
                );
            }
            else {
                javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Aucun visiteur trouvé avec ce matricule."
                );
            }
        }
    }
}
