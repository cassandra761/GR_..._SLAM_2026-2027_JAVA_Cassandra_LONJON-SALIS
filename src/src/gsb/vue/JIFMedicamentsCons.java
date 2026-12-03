
package src.gsb.vue;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;

public class JIFMedicamentsCons extends JIFMedicaments implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JButton premier;
    private JButton suivant;
    private JButton precedent;
    private JButton dernier;

    private ArrayList<Medicaments> lesMedicaments;
    private int indiceEnCours;

    public JIFMedicamentsCons() {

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
        setTitle("Consultation des médicaments");

        lesMedicaments = MedicamentsDao.retournerCollectionDesMedicaments();

        indiceEnCours = 0;

        if (lesMedicaments != null && !lesMedicaments.isEmpty()) {
            remplirText(lesMedicaments.get(0));
        }
    }

    public JIFMedicamentsCons(Medicaments unMedicament) {

        this();

        if (unMedicament != null) {
            remplirText(unMedicament);

            for (int i = 0; i < lesMedicaments.size(); i++) {
                if (lesMedicaments.get(i).getDepotlegal()
                        .equals(unMedicament.getDepotlegal())) {
                    indiceEnCours = i;
                    break;
                }
            }
        }
    }

    public void actionPerformed(ActionEvent evt) {

        if (lesMedicaments == null || lesMedicaments.isEmpty()) {
            return;
        }

        Object source = evt.getSource();

        if (source == premier) {
            indiceEnCours = 0;
        }
        else if (source == dernier) {
            indiceEnCours = lesMedicaments.size() - 1;
        }
        else if (source == precedent) {
            if (indiceEnCours > 0) {
                indiceEnCours--;
            }
        }
        else if (source == suivant) {
            if (indiceEnCours < lesMedicaments.size() - 1) {
                indiceEnCours++;
            }
        }

        remplirText(lesMedicaments.get(indiceEnCours));
    }
}
