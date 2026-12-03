
package src.gsb.vue;

import src.gsb.modele.Visiteur;

public class JIFVisiteurFiche extends JIFVisiteur {

    private static final long serialVersionUID = 1L;

    public JIFVisiteurFiche(Visiteur unVisiteur) {

        super();

        remplirText(unVisiteur);

        setTitle("Fiche du visiteur");
    }
}
