
package src.gsb.vue;

import src.gsb.modele.Medecin;
import src.gsb.modele.dao.MedecinDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class JIFMedecinCons extends JIFMedecin implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JButton premier;
    private JButton suivant;
    private JButton precedent;
    private JButton dernier;

    private ArrayList<Medecin> lesMedecins;
    private int indiceEnCours;

    public JIFMedecinCons() {
        super();

        premier = new JButton("Premier");
        suivant = new JButton("Suivant");
        precedent = new JButton("Precedent");
        dernier = new JButton("Dernier");

        pBoutons.add(premier);
        pBoutons.add(suivant);
        pBoutons.add(precedent);
        pBoutons.add(dernier);

        premier.addActionListener(this);
        suivant.addActionListener(this);
        precedent.addActionListener(this);
        dernier.addActionListener(this);

        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Consultation données Medecin");

        lesMedecins = MedecinDao.retournerCollectionDesMedecins();
        indiceEnCours = 0;

        if (lesMedecins != null && !lesMedecins.isEmpty()) {
            remplirText(lesMedecins.get(0));
        }

        addInternalFrameListener(new InternalFrameAdapter() {
            public void internalFrameClosing(InternalFrameEvent e) {
                // Action lors de la fermeture si nécessaire
            }
        });
    }

    // Constructeur permettant d'afficher directement un médecin sélectionné
    public JIFMedecinCons(Medecin unMedecin) {
        this();

        if (unMedecin != null) {
            remplirText(unMedecin);

            for (int i = 0; i < lesMedecins.size(); i++) {
                if (lesMedecins.get(i).getCodeMed()
                        .equals(unMedecin.getCodeMed())) {
                    indiceEnCours = i;
                    break;
                }
            }
        }
    }

    public void actionPerformed(ActionEvent evt) {

        if (lesMedecins == null || lesMedecins.isEmpty()) {
            return;
        }

        Object source = evt.getSource();

        if (source == premier) {
            indiceEnCours = 0;
        }
        else if (source == dernier) {
            indiceEnCours = lesMedecins.size() - 1;
        }
        else if (source == precedent) {
            if (indiceEnCours > 0) {
                indiceEnCours--;
            }
        }
        else if (source == suivant) {
            if (indiceEnCours < lesMedecins.size() - 1) {
                indiceEnCours++;
            }
        }

        remplirText(lesMedecins.get(indiceEnCours));
    }
}
