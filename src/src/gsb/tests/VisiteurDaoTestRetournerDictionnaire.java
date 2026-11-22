package src.gsb.tests;

import src.gsb.modele.Visiteur;
import src.gsb.modele.dao.VisiteurDao;
import java.util.ArrayList;
import java.util.HashMap;

public class VisiteurDaoTestRetournerDictionnaire {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Création d'un dictionnaire de visiteur
        HashMap<String, Visiteur> unDicco = new HashMap<String, Visiteur>();
        // Récupération du dictionnaire depuis la base de données
        unDicco = VisiteurDao.retournerDictionnaireDesVisiteur();
        // Vérification de la présence du mévisiteur a131
        if (unDicco.containsKey("a131")) {
        	// Affichage du nom commercial du visiteur
            System.out.println(unDicco.get("a131").getMatricule());
		}
	}
}
