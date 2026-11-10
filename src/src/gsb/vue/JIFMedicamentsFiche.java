package src.gsb.vue;

import src.gsb.modele.Medicaments;

public class JIFMedicamentsFiche extends JIFMedicaments{
	private static final long serialVersionUID = 1L;

	public JIFMedicamentsFiche(Medicaments unMedicaments) {
		super();
		this.remplirText(unMedicaments);

	}

}
