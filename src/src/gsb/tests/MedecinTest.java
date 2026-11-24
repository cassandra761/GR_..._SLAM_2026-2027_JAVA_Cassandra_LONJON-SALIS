
package src.gsb.tests;

import src.gsb.modele.Medecin;
import src.gsb.modele.Localite;

public class MedecinTest {

    public static void main(String[] args) {

        // Création d'une localité
        Localite uneLocalite = new Localite("75000", "Paris");

        // Création d'un médecin
        Medecin unMedecin = new Medecin(
            "M001",
            "Martin",
            "Paul",
            "10 rue de Paris",
            uneLocalite,
            "0601020304",
            "Fort",
            "Cardiologie"
        );

        System.out.println("===== TEST MEDECIN =====");
        System.out.println("Code médecin : " + unMedecin.getCodeMed());
        System.out.println("Nom : " + unMedecin.getNom());
        System.out.println("Prénom : " + unMedecin.getPrenom());
        System.out.println("Adresse : " + unMedecin.getAdresse());
        System.out.println("Code postal : " + unMedecin.getLaLocalite().getCodePostal());
        System.out.println("Ville : " + unMedecin.getLaLocalite().getVille());
        System.out.println("Téléphone : " + unMedecin.getTelephone());
        System.out.println("Potentiel : " + unMedecin.getPotentiel());
        System.out.println("Spécialité : " + unMedecin.getSpecialite());

        // Test des setters
        unMedecin.setNom("Dupont");
        unMedecin.setSpecialite("Dermatologie");

        System.out.println("\n===== APRES MODIFICATION =====");
        System.out.println("Nouveau nom : " + unMedecin.getNom());
        System.out.println("Nouvelle spécialité : " + unMedecin.getSpecialite());

        System.out.println("\nFin du test.");
    }
}
