package src.gsb.tests;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

import java.util.HashMap;

public class MedicamentsDaoTestRetournerDictionnaire {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Création d'un dictionnaire de médicaments
        HashMap<String, Medicaments> unDicco = new HashMap<String, Medicaments>();
        // Récupération du dictionnaire depuis la base de données
        unDicco = MedicamentsDao.retournerDictionnaireDesMedicaments();
        // Vérification de la présence du médicament m002
        if (unDicco.containsKey("3MYC7")) {
        	// Affichage du nom commercial du médicament
            System.out.println(unDicco.get("3MYC7").getNomcommerciale());
		}
	}
}
