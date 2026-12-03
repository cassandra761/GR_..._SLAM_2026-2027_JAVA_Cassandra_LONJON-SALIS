
package src.gsb.modele.dao;

import src.gsb.modele.Famille;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class FamilleDao {

    public static ArrayList<Famille> retournerListeDesFamilles() {

        ArrayList<Famille> listeFamilles = new ArrayList<Famille>();

        String requete =
            "SELECT DISTINCT FAM_CODE, FAM_LIBELLE " +
            "FROM MEDICAMENT " +
            "WHERE FAM_CODE IS NOT NULL " +
            "ORDER BY FAM_CODE";

        ResultSet rs = ConnexionMySql.execReqSelection(requete);

        try {

            while (rs != null && rs.next()) {

                Famille uneFamille = new Famille(
                    rs.getString("FAM_CODE"),
                    rs.getString("FAM_LIBELLE")
                );

                listeFamilles.add(uneFamille);
            }

        } catch (SQLException e) {

            System.out.println("Erreur lors de la récupération des familles : "
                    + e.getMessage());

        } finally {

            ConnexionMySql.fermerConnexionBd();
        }

        return listeFamilles;
    }
}
