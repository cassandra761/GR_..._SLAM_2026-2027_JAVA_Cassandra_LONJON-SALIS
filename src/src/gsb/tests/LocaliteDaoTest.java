
package src.gsb.tests;

import src.gsb.modele.Localite;
import src.gsb.modele.dao.LocaliteDao;

public class LocaliteDaoTest {

    public static void main(String[] args) {

        // Recherche d'une localité avec son code postal
        String codePostal = "75000";

        Localite uneLocalite = LocaliteDao.rechercher(codePostal);

        if (uneLocalite != null) {

            System.out.println("Localité trouvée !");
            System.out.println("Code postal : " + uneLocalite.getCodePostal());
            System.out.println("Ville : " + uneLocalite.getVille());

        } else {

            System.out.println("Aucune localité trouvée pour le code postal : " + codePostal);
        }

        System.out.println("Fin du test.");
    }
}
