
package src.gsb.vue;

import src.gsb.modele.Medecin;
import src.gsb.modele.dao.MedecinDao;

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

public class JIFMedecinListeDic extends javax.swing.JInternalFrame
        implements ActionListener {

    private static final long serialVersionUID = 1L;

    private HashMap<String, Medecin> diccoMedecin;
    private JTable table;
    private JTextField JTcodeMedecin;
    private JButton JBafficherFiche;

    private MenuPrincipal fenetreContainer;

    public JIFMedecinListeDic(MenuPrincipal fenetreContainer) {

        this.fenetreContainer = fenetreContainer;

        setTitle("Liste des médecins");
        setSize(600, 400);
        setClosable(true);
        setVisible(true);

        diccoMedecin = MedecinDao.retournerDictionnaireDesMedecins();

        String[] entetes = {"Code", "Nom", "Prenom", "Ville"};

        DefaultTableModel modele = new DefaultTableModel(entetes, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (diccoMedecin != null) {
            for (Medecin unMedecin : diccoMedecin.values()) {

                String ville = "";

                if (unMedecin.getLaLocalite() != null) {
                    ville = unMedecin.getLaLocalite().getVille();
                }

                Object[] ligne = {
                    unMedecin.getCodeMed(),
                    unMedecin.getNom(),
                    unMedecin.getPrenom(),
                    ville
                };

                modele.addRow(ligne);
            }
        }

        table = new JTable(modele);
        add(new JScrollPane(table));

        // Sélection simple : remplir le champ avec le code médecin
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int ligne = table.getSelectedRow();
                JTcodeMedecin.setText(
                    table.getValueAt(ligne, 0).toString()
                );
            }
        });

        // Double-clic : ouvrir JIFMedecinCons
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2
                        && e.getButton() == MouseEvent.BUTTON1) {

                    int ligne = table.rowAtPoint(e.getPoint());

                    if (ligne != -1) {
                        String codeMedecin =
                            table.getValueAt(ligne, 0).toString();

                        Medecin unMedecin =
                            diccoMedecin.get(codeMedecin);

                        if (unMedecin != null) {
                            fenetreContainer.ouvrirFenetre(
                                new JIFMedecinCons(unMedecin)
                            );
                        }
                    }
                }
            }
        });

        JTcodeMedecin = new JTextField(10);
        JBafficherFiche = new JButton("Afficher");

        JBafficherFiche.addActionListener(this);

        javax.swing.JPanel panneauBas = new javax.swing.JPanel();
        panneauBas.add(JTcodeMedecin);
        panneauBas.add(JBafficherFiche);

        add(panneauBas, java.awt.BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == JBafficherFiche) {

            String codeMedecin = JTcodeMedecin.getText();

            Medecin unMedecin = diccoMedecin.get(codeMedecin);

            if (unMedecin != null) {
                fenetreContainer.ouvrirFenetre(
                    new JIFMedecinFiche(unMedecin)
                );
            }
            else {
                javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Aucun médecin trouvé avec ce code."
                );
            }
        }
    }
}
