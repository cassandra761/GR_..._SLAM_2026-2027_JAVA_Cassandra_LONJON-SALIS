
package src.gsb.vue;

import src.gsb.modele.Visiteur;
import src.gsb.modele.dao.VisiteurDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

import javax.swing.JButton;
import javax.swing.JInternalFrame;

public class JIFVisiteurCons extends JIFVisiteur
        implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JButton premier;
    private JButton suivant;
    private JButton precedent;
    private JButton dernier;

    // Collection contenant tous les visiteurs.
    private ArrayList<Visiteur> lesVisiteurs;

    // Indice du visiteur actuellement affiché.
    private int indiceEnCours;

    public JIFVisiteurCons() {

        super();

        // Création des boutons de navigation.
        premier = new JButton("Premier");
        suivant = new JButton("Suivant");
        precedent = new JButton("Precedent");
        dernier = new JButton("Dernier");

        // Ajout des boutons au panneau existant.
        pBoutons.add(premier);
        pBoutons.add(suivant);
        pBoutons.add(precedent);
        pBoutons.add(dernier);

        // Ajout des écouteurs sur les boutons.
        premier.addActionListener(this);
        suivant.addActionListener(this);
        precedent.addActionListener(this);
        dernier.addActionListener(this);

        // Configuration de la fenêtre.
        setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        setTitle("Consultation des visiteurs");

        // Récupération de tous les visiteurs.
        lesVisiteurs =
                VisiteurDao.retournerCollectionDesVisiteurs();

        indiceEnCours = 0;

        // Affichage du premier visiteur au démarrage.
        if (lesVisiteurs != null && !lesVisiteurs.isEmpty()) {

            remplirText(lesVisiteurs.get(indiceEnCours));

        } else {

            viderText();
        }

        pack();
    }

    /*
     * Ce constructeur est utilisé lors du double-clic
     * dans la liste des visiteurs.
     */
    public JIFVisiteurCons(Visiteur unVisiteur) {

        // Initialisation de la fenêtre et des boutons.
        this();

        if (unVisiteur != null) {

            // Affichage du visiteur sélectionné.
            remplirText(unVisiteur);

            // Recherche de sa position dans la collection.
            // Cela permet de conserver une navigation correcte.
            if (lesVisiteurs != null) {

                for (int i = 0; i < lesVisiteurs.size(); i++) {

                    if (Objects.equals(
                            lesVisiteurs.get(i).getMatricule(),
                            unVisiteur.getMatricule())) {

                        indiceEnCours = i;
                        break;
                    }
                }
            }
        }
    }

    // Gestion des boutons de navigation.
    @Override
    public void actionPerformed(ActionEvent evt) {

        // Vérification que la collection n'est pas vide.
        if (lesVisiteurs == null || lesVisiteurs.isEmpty()) {
            return;
        }

        Object source = evt.getSource();

        // Afficher le premier visiteur.
        if (source == premier) {

            indiceEnCours = 0;

        }

        // Afficher le dernier visiteur.
        else if (source == dernier) {

            indiceEnCours = lesVisiteurs.size() - 1;

        }

        // Afficher le visiteur précédent.
        else if (source == precedent) {

            if (indiceEnCours > 0) {
                indiceEnCours--;
            }

        }

        // Afficher le visiteur suivant.
        else if (source == suivant) {

            if (indiceEnCours < lesVisiteurs.size() - 1) {
                indiceEnCours++;
            }
        }

        // Actualisation des champs avec le visiteur choisi.
        remplirText(lesVisiteurs.get(indiceEnCours));
    }
}
