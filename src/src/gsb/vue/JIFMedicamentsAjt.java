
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

        // Écouteur du bouton
        ajouter.addActionListener(this);

        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Ajout de médicaments");

        // Vider les champs au démarrage
        viderText();

        // Vider les champs lors de la fermeture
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

        if (evt.getSource() == ajouter) {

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

                // Récupération des données saisies
                String depotlegal = JTdepot.getText().trim();
                String nom = JTnom.getText().trim();
                String composition = JTcomposition.getText().trim();
                String effets = JTeffet.getText().trim();
                String contreindication = JTcontreindication.getText().trim();

                Float prix = Float.parseFloat(
                    JTprix.getText().trim().replace(",", ".")
                );

                String codefamille = JTcodefam.getText().trim();
                String libfamille = JTlib.getText().trim();

                // Création de l'objet Medicaments
                Medicaments leMedicaments = new Medicaments(depotlegal,nom,composition,effets,contreindication,prix,codefamille,libfamille);

                // Enregistrement dans la base de données
                int resultat = MedicamentsDao.ajouterMedicaments(leMedicaments);

                // Vérification de l'enregistrement
                if (resultat > 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Médicament enregistré avec succès !"
                    );

                    // Vider les champs après l'enregistrement
                    viderText();

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "L'enregistrement du médicament a échoué."
                    );
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Le prix doit être un nombre valide."
                );

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de l'enregistrement du médicament : "
                    + e.getMessage()
                );

                e.printStackTrace();
            }
        }
    }
}
