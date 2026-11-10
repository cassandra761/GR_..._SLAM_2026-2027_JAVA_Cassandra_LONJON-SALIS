
package src.gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import java.lang.String;

import src.gsb.modele.Medicaments;

public class MedicamentsDao {

    /**
     * Recherche un médicament à partir de son dépôt légal.
     *
     * @param depotlegal depot légal du médicament
     * @return le médicament recherché
     */
    public static Medicaments rechercher(String depotlegal) {
        Medicaments unMedicaments = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL = '" + depotlegal + "'");
        try {
            if (reqSelection != null && reqSelection.next()) {
                unMedicaments = new Medicaments(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));
            }
        }
        
        catch (SQLException e) {
            System.out.println("Erreur rechercher() pour le médicament : " + depotlegal);
            e.printStackTrace();
        }

        finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return unMedicaments;
    }


    /**
     * Retourne la collection de tous les médicaments.
     *
     * @return une collection de médicaments
     */
    public static ArrayList<Medicaments> retournerCollectionDesMedicaments() {
        ArrayList<Medicaments> collectionDesMedicaments = new ArrayList<Medicaments>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT");

        try {
            if (reqSelection != null) {
                while (reqSelection.next()) {
                    Medicaments unMedicaments = new Medicaments(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));
                    collectionDesMedicaments.add(unMedicaments);
                }
            }
        }
        catch (SQLException e) {
            System.out.println("Erreur retournerCollectionDesMedicaments()");
            e.printStackTrace();
        }

        finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return collectionDesMedicaments;
    }


    /**
     * Retourne un dictionnaire de tous les médicaments.
     *
     * @return un dictionnaire avec le dépôt légal comme clé
     */
    public static HashMap<String, Medicaments> retournerDictionnaireDesMedicaments() {
        HashMap<String, Medicaments> dictionnaireDesMedicaments = new HashMap<String, Medicaments>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT");

        try {
            if (reqSelection != null) {
                while (reqSelection.next()) {
                    String depotlegal = reqSelection.getString(1);
                    Medicaments unMedicaments = new Medicaments(depotlegal,reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getFloat(6),reqSelection.getString(7),reqSelection.getString(8));
                    dictionnaireDesMedicaments.put(depotlegal, unMedicaments);
                }
            }
        }
        catch (SQLException e) {

            System.out.println("Erreur retournerDictionnaireDesMedicaments()");
            e.printStackTrace();

        }

        finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return dictionnaireDesMedicaments;
    }

    /**
     * Ajoute un médicament dans la base de données.
     *
     * @param unMedicaments le médicament à ajouter
     */
    public static void ajouterMedicaments(Medicaments unMedicaments) {

        String requete = "INSERT INTO MEDICAMENT VALUES ('"
            + unMedicaments.getDepotlegal() + "', '"
            + unMedicaments.getNomcommerciale() + "', '"
            + unMedicaments.getComposition() + "', '"
            + unMedicaments.getEffets() + "', '"
            + unMedicaments.getContreindication() + "', "
            + unMedicaments.getPrixechantillon() + ", '"
            + unMedicaments.getCodefamille() + "', '"
            + unMedicaments.getLibfamille() + "')";

        ConnexionMySql.execReqMaj(requete);

        ConnexionMySql.fermerConnexionBd();
    }


}
