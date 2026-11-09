package src.gsb.service;

import src.gsb.modele.Visiteur;
import src.gsb.modele.dao.VisiteurDao;

public class VisiteurService {
	public static Visiteur rechercherMedicaments(String uneMatricule){
		Visiteur unVisiteur = null;
		try{
			if (uneMatricule==null) {
				throw new Exception("Donnee obligatoire : Matricule");
			}
			unVisiteur = VisiteurDao.rechercher(uneMatricule);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unVisiteur;
	}
	

}

