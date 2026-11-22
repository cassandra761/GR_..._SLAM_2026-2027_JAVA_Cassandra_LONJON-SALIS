
package src.gsb.vue;

import src.gsb.modele.Visiteur;
import src.gsb.modele.dao.VisiteurDao;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

public class JIFVisiteurListeDic extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private HashMap<String, Visiteur> diccoVisiteur;

    protected JPanel p;
    protected JScrollPane scrollPane;
    protected JPanel pSaisie;
    protected JTextField JTmatricule;
    protected JButton JBafficherFiche;
    protected MenuPrincipal fenetreContainer;
    protected JTable table;

    public JIFVisiteurListeDic(MenuPrincipal uneFenetreContainer) {

        super("Liste des visiteurs", true, true, true, true);

        fenetreContainer = uneFenetreContainer;

        // Récupération des visiteurs dans la collection
        diccoVisiteur = VisiteurDao.retournerDictionnaireDesVisiteur();

        p = new JPanel(new BorderLayout());

        // Création du tableau
        String[][] data = new String[diccoVisiteur.size()][4];

        int i = 0;

        for (Map.Entry<String, Visiteur> uneEntree : diccoVisiteur.entrySet()) {

            Visiteur unVisiteur = uneEntree.getValue();

            data[i][0] = unVisiteur.getMatricule();
            data[i][1] = unVisiteur.getNom();
            data[i][2] = unVisiteur.getPrenom();

            if (unVisiteur.getLaLocalite() != null) {
                data[i][3] = unVisiteur.getLaLocalite().getVille();
            } else {
                data[i][3] = "";
            }

            i++;
        }

        String[] columnNames = {
            "Matricule",
            "Nom",
            "Prénom",
            "Ville"
        };

        table = new JTable(data, columnNames);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Sélection d'une ligne dans le tableau
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int ligne = table.getSelectedRow();

                JTmatricule.setText(
                    table.getValueAt(ligne, 0).toString()
                );
            }
        });

        scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(600, 300));

        p.add(scrollPane, BorderLayout.CENTER);

        // Panneau de saisie
        pSaisie = new JPanel(new FlowLayout());

        JTmatricule = new JTextField(15);

        JBafficherFiche = new JButton("Afficher Fiche Visiteur");
        JBafficherFiche.addActionListener(this);

        pSaisie.add(JTmatricule);
        pSaisie.add(JBafficherFiche);

        p.add(pSaisie, BorderLayout.SOUTH);

        Container contentPane = getContentPane();
        contentPane.add(p);

        pack();
    }

    @Override
    public void actionPerformed(ActionEvent arg0) {

        Object source = arg0.getSource();

        if (source == JBafficherFiche) {

            String matricule = JTmatricule.getText().trim();

            if (diccoVisiteur.containsKey(matricule)) {

                Visiteur unVisiteur = diccoVisiteur.get(matricule);

                fenetreContainer.ouvrirFenetre(
                    new JIFVisiteurFiche(unVisiteur)
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Aucun visiteur trouvé avec ce matricule."
                );
            }
        }
    }
}
