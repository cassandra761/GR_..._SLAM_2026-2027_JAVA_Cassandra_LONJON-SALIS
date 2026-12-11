
package src.gsb.vue;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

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

public class JIFMediacamentsListeDic extends javax.swing.JInternalFrame
        implements ActionListener {

    private static final long serialVersionUID = 1L;

    private HashMap<String, Medicaments> diccoMedicaments;
    private JTable table;
    private JTextField JTdepot;
    private JButton JBafficherFiche;

    private MenuPrincipal fenetreContainer;

    public JIFMediacamentsListeDic(MenuPrincipal fenetreContainer) {

        this.fenetreContainer = fenetreContainer;

        setTitle("Liste des médicaments");
        setSize(600, 400);
        setClosable(true);
        setVisible(true);

        diccoMedicaments =
            MedicamentsDao.retournerDictionnaireDesMedicaments();

        String[] entetes = {"Code", "Nom", "Famille"};
        
        //obligatoire sans ça rien ne fonctionne
        DefaultTableModel modele = new DefaultTableModel(entetes, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (diccoMedicaments != null) {
            for (Medicaments unMedicament : diccoMedicaments.values()) {

                Object[] ligne = {
                    unMedicament.getDepotlegal(),
                    unMedicament.getNomcommerciale(),
                    unMedicament.getLibfamille()
                };

                modele.addRow(ligne);
            }
        }

        table = new JTable(modele);
        add(new JScrollPane(table));

        // Sélection simple : remplir le champ avec le code médicament
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int ligne = table.getSelectedRow();

                JTdepot.setText(
                    table.getValueAt(ligne, 0).toString()
                );
            }
        });

        // Double-clic : ouvrir JIFMedicamentsCons
        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2
                        && e.getButton() == MouseEvent.BUTTON1) {

                    int ligne = table.rowAtPoint(e.getPoint());

                    if (ligne != -1) {

                        String depotLegal =
                            table.getValueAt(ligne, 0).toString();

                        Medicaments unMedicament =
                            diccoMedicaments.get(depotLegal);

                        if (unMedicament != null) {
                            fenetreContainer.ouvrirFenetre(
                                new JIFMedicamentsCons(unMedicament)
                            );
                        }
                    }
                }
            }
        });

        JTdepot = new JTextField(10);
        JBafficherFiche = new JButton("Afficher");

        JBafficherFiche.addActionListener(this);

        javax.swing.JPanel panneauBas = new javax.swing.JPanel();
        panneauBas.add(JTdepot);
        panneauBas.add(JBafficherFiche);

        add(panneauBas, java.awt.BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == JBafficherFiche) {

            String depotLegal = JTdepot.getText();

            Medicaments unMedicament =
                diccoMedicaments.get(depotLegal);

            if (unMedicament != null) {
                fenetreContainer.ouvrirFenetre(
                    new JIFMedicamentsFiche(unMedicament)
                );
            }
            else {
                javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Aucun médicament trouvé avec ce code."
                );
            }
        }
    }
}
