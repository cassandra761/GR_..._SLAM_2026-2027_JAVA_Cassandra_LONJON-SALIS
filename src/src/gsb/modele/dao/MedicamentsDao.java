
package src.gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import src.gsb.modele.Medicaments;

public class MedicamentsDao {

    public static Medicaments rechercher(String depotlegal) {
        Medicaments unMedicaments = null;

        ResultSet reqSelection = ConnexionMySql.execReqSelection(
            "select * from MEDICAMENT where MED_DEPOTLEGAL = '" + depotlegal + "'"
        );

        try {
            if (reqSelection != null && reqSelection.next()) {
                unMedicaments = new Medicaments(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));
            }
        } catch (SQLException e) {
            System.out.println("Erreur rechercher() pour le médicament : " + depotlegal);
            e.printStackTrace();
        } finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return unMedicaments;
    }

    public static ArrayList<Medicaments> retournerCollectionDesMedicaments() {
        ArrayList<Medicaments> collectionDesMedicaments = new ArrayList<Medicaments>();

        ResultSet reqSelection = ConnexionMySql.execReqSelection(
            "select * from MEDICAMENT"
        );

        try {
            if (reqSelection != null) {
                while (reqSelection.next()) {
                    Medicaments unMedicaments = new Medicaments(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));

                    collectionDesMedicaments.add(unMedicaments);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erreur retournerCollectionDesMedicaments()");
            e.printStackTrace();
        } finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return collectionDesMedicaments;
    }

    public static HashMap<String, Medicaments> retournerDictionnaireDesMedicaments() {
        HashMap<String, Medicaments> dictionnaireDesMedicaments =
            new HashMap<String, Medicaments>();

        ResultSet reqSelection = ConnexionMySql.execReqSelection(
            "select * from MEDICAMENT"
        );

        try {
            if (reqSelection != null) {
                while (reqSelection.next()) {
                    String depotlegal = reqSelection.getString(1);

                    Medicaments unMedicaments = new Medicaments(depotlegal,reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));

                    dictionnaireDesMedicaments.put(depotlegal, unMedicaments);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erreur retournerDictionnaireDesMedicaments()");
            e.printStackTrace();
        } finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return dictionnaireDesMedicaments;
    }

    /**
     * Ajoute un médicament dans la base de données.
     */

    public static int ajouterMedicaments(Medicaments unMedicaments) {

        String requete = "INSERT INTO MEDICAMENT VALUES ('"
            + unMedicaments.getDepotlegal() + "', '"
            + unMedicaments.getNomcommerciale() + "', '"
            + unMedicaments.getComposition() + "', '"
            + unMedicaments.getEffets() + "', '"
            + unMedicaments.getContreindication() + "', "
            + unMedicaments.getPrixechantillon() + ", '"
            + unMedicaments.getCodefamille() + "', '"
            + unMedicaments.getLibfamille() + "')";

        System.out.println("Requête SQL : " + requete);

        int resultat = ConnexionMySql.execReqMaj(requete);

        ConnexionMySql.fermerConnexionBd();

        return resultat;
    }
	

/**
 * Retourne les médicaments appartenant à une famille.
 *
 * @param codefamille code de la famille recherchée
 * @return liste des médicaments de cette famille
 */
	public static ArrayList<Medicaments> retournerMedicamentsParFamille(String codefamille) {
	
	    ArrayList<Medicaments> listeMedicaments = new ArrayList<Medicaments>();
	
	    String requete = "SELECT * FROM MEDICAMENT WHERE FAM_CODE = '" + codefamille + "'";
	
	    ResultSet reqSelection = ConnexionMySql.execReqSelection(requete);
	
	    try {
	        if (reqSelection != null) {
	            while (reqSelection.next()) {
	
	                Medicaments unMedicaments = new Medicaments(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));
	
	                listeMedicaments.add(unMedicaments);
	            }
	        }
	    } catch (SQLException e) {
	        System.out.println("Erreur retournerMedicamentsParFamille()");
	        e.printStackTrace();
	    } finally {
	        ConnexionMySql.fermerConnexionBd();
	    }
	
	    return listeMedicaments;
}

}
