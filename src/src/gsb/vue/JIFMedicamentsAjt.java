
package src.gsb.vue;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class JIFMedicamentsAjt extends JIFMedicaments implements ActionListener {
    private static final long serialVersionUID = 1L;
    private JButton ajouter;
    private ArrayList<Medicaments> lesMedicamentss;
    private int indiceEnCours;
    public JIFMedicamentsAjt() {
    	
        super();
        // Création du bouton Ajouter
        ajouter = new JButton("Ajouter");
        pBoutons.add(ajouter);
        
        // Déclaration des événements
        ajouter.addActionListener(this);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Ajout de médicaments");
        
        // Récupération des médicaments
        lesMedicamentss = MedicamentsDao.retournerCollectionDesMedicaments();
        indiceEnCours = 0;
        
        // Vérification de la collection
        if (lesMedicamentss != null && !lesMedicamentss.isEmpty()) {
            Medicaments leMedicaments = lesMedicamentss.get(0);
            remplirText(leMedicaments);
        }
        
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
            if (lesMedicamentss == null || lesMedicamentss.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Aucun médicament disponible.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            indiceEnCours = 0;
            Medicaments leMedicaments = lesMedicamentss.get(indiceEnCours);
            remplirText(leMedicaments);
        }
    }
}
