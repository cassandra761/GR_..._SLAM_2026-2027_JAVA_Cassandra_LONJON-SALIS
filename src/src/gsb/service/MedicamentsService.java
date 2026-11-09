package src.gsb.service;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;

public class MedicamentsService {
	public static Medicaments rechercherMedicaments(String unDepotLegal){
		Medicaments unMedicaments = null;
		try{
			if (unDepotLegal==null) {
				throw new Exception("Donnee obligatoire : Depot Legal");
			}
			unMedicaments = MedicamentsDao.rechercher(unDepotLegal);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unMedicaments;
	}
	

}
