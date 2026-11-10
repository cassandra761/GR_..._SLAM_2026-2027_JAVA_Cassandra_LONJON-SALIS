
package src.gsb.vue;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class JIFMedicamentsAjt extends JIFMedicaments implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JButton ajouter;

    public JIFMedicamentsAjt() {
        super();
        // Création du bouton Ajouter
        ajouter = new JButton("Ajouter");
        pBoutons.add(ajouter);

        // Déclaration des événements
        ajouter.addActionListener(this);

        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Ajout de médicaments");

        // Les champs sont vides au démarrage
        viderText();

        // Écouteur lors de la fermeture de la fenêtre
        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                viderText();
            }
        });
        pack();
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        if (source == ajouter) {
            try {
                // Vérification des champs obligatoires
                if (JTdepot.getText().trim().isEmpty()
                    || JTnom.getText().trim().isEmpty()
                    || JTprix.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Veuillez remplir les champs obligatoires."
                    );
                    return;
                }

                // Récupération des informations
                String depotlegal = JTdepot.getText();
                String nom = JTnom.getText();
                String composition = JTcomposition.getText();
                String effets = JTeffet.getText();
                String contreindication = JTcontreindication.getText();
                Float prix = Float.parseFloat(JTprix.getText());
                String codefamille = JTcodefam.getText();
                String libfamille = JTlib.getText();

                // Création du médicament
                Medicaments leMedicaments = new Medicaments(depotlegal,nom,composition,effets,contreindication,prix,codefamille,libfamille);

                // Ajout dans la base de données
                MedicamentsDao.ajouterMedicaments(leMedicaments);
                JOptionPane.showMessageDialog(
                    this,
                    "Médicament ajouté avec succès !"
                );

                // Vider les champs après l'ajout
                viderText();

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Le prix doit être un nombre valide."
                );

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de l'ajout du médicament."
                );

                e.printStackTrace();
            }
        }
    }
}
