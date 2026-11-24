package src.gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import src.gsb.modele.Localite;
import src.gsb.modele.Visiteur;

public class VisiteurDao {

    /**
     * Recherche un visiteur à partir de son matricule.
     *
     * @param matricule matricule du visiteur
     * @return le visiteur recherché
     */
    public static Visiteur rechercher(String matricule) {
        Visiteur unVisiteur = null;
        Localite uneLocalite = null;
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR where MATRICULE = '" + matricule + "'");
        try {
            if (reqSelection != null && reqSelection.next()) {
                uneLocalite = LocaliteDao.rechercher(reqSelection.getString(7));
                unVisiteur = new Visiteur(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getString(6),uneLocalite,reqSelection.getString(8),reqSelection.getString(9),reqSelection.getInt(10),reqSelection.getString(11),reqSelection.getString(12));
            }
        }
        
        catch (SQLException e) {
            System.out.println("Erreur rechercher() pour le visiteur : " + matricule);
            e.printStackTrace();
        }
        
        finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return unVisiteur;
    }


    /**
     * Retourne la collection de tous les visiteurs.
     *
     * @return une collection de visiteurs
     */
    public static ArrayList<Visiteur> retournerCollectionDesVisiteurs() {
        ArrayList<Visiteur> collectionDesVisiteurs = new ArrayList<Visiteur>();
        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR");
        try {
            if (reqSelection != null) {
                while (reqSelection.next()) {
                    Localite uneLocalite = LocaliteDao.rechercher(reqSelection.getString(7));
                    Visiteur unVisiteur = new Visiteur(reqSelection.getString(1),reqSelection.getString(2),reqSelection.getString(3),reqSelection.getString(4),reqSelection.getString(5),reqSelection.getString(6),uneLocalite,reqSelection.getString(8),reqSelection.getString(9),reqSelection.getInt(10),reqSelection.getString(11),reqSelection.getString(12));
                    collectionDesVisiteurs.add(unVisiteur);
                }
            }
        }
        
        catch (SQLException e) {
            System.out.println("Erreur retournerCollectionDesVisiteurs()");
            e.printStackTrace();
        }
        
        finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return collectionDesVisiteurs;
    }


    /**
     * Retourne un dictionnaire de tous les visiteurs.
     *
     * @return un dictionnaire avec le matricule comme clé
     */
    public static HashMap<String, Visiteur> retournerDictionnaireDesVisiteur() {

        HashMap<String, Visiteur> dictionnaireDesVisiteurs = new HashMap<String, Visiteur>();

        ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR");

        try {
            if (reqSelection != null) {
                while (reqSelection.next()) {

                    String matricule = reqSelection.getString(1);

                    Localite uneLocalite = LocaliteDao.rechercher(reqSelection.getString(7));

                    Visiteur unVisiteur = new Visiteur(
                            matricule,
                            reqSelection.getString(2),
                            reqSelection.getString(3),
                            reqSelection.getString(4),
                            reqSelection.getString(5),
                            reqSelection.getString(6),
                            uneLocalite,
                            reqSelection.getString(8),
                            reqSelection.getString(9),
                            reqSelection.getInt(10),
                            reqSelection.getString(11),
                            reqSelection.getString(12)
                    );

                    dictionnaireDesVisiteurs.put(matricule, unVisiteur);
                }
            }
        }
        catch (SQLException e) {
            System.out.println("Erreur retournerDictionnaireDesVisiteurs()");
            e.printStackTrace();
        }
        finally {
            ConnexionMySql.fermerConnexionBd();
        }

        return dictionnaireDesVisiteurs;
    }
    

	public static int ajouterVisiteur(Visiteur unVisiteur) {
	
	    String requete = "INSERT INTO VISITEUR VALUES ('"
	    	    + unVisiteur.getMatricule() + "', '"
	            + unVisiteur.getNom() + "', '"
	            + unVisiteur.getPrenom() + "', '"
	            + unVisiteur.getLogin() + "', '"
	            + unVisiteur.getMdp() + "', '"
	            + unVisiteur.getAdresse() + "', '"
	            + unVisiteur.getLaLocalite().getCodePostal() + "', '"
	            + unVisiteur.getTelephone() + "', '"
	            + unVisiteur.getDateEntree() + "', "
	            + unVisiteur.getPrime() + ", '"
	            + unVisiteur.getCodeUnite() + "', '"
	            + unVisiteur.getNomUnite() + "')";
	
	    int resultat = ConnexionMySql.execReqMaj(requete);
	
	    ConnexionMySql.fermerConnexionBd();
	
	    return resultat;
	}

}



