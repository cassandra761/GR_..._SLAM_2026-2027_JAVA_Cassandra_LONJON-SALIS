
package src.gsb.tests;

import src.gsb.modele.Medicaments;

public class MedicamentsTest {

    public static void main(String[] args) {

        // Création d'un médicament
        Medicaments unMedicament = new Medicaments(
            "MED001",
            "Doliprane",
            "Paracétamol",
            "Soulage la douleur et la fièvre",
            "Ne pas dépasser la dose prescrite",
            2.50f,
            "ANA",
            "Antalgiques"
        );

        System.out.println("===== TEST MEDICAMENTS =====");
        System.out.println("Dépôt légal : " + unMedicament.getDepotlegal());
        System.out.println("Nom commercial : " + unMedicament.getNomcommerciale());
        System.out.println("Composition : " + unMedicament.getComposition());
        System.out.println("Effets : " + unMedicament.getEffets());
        System.out.println("Contre-indication : " + unMedicament.getContreindication());
        System.out.println("Prix échantillon : " + unMedicament.getPrixechantillon());
        System.out.println("Code famille : " + unMedicament.getCodefamille());
        System.out.println("Libellé famille : " + unMedicament.getLibfamille());

        // Test des setters
        unMedicament.setNomcommerciale("Doliprane modifié");
        unMedicament.setPrixechantillon(3.00f);

        System.out.println("\n===== APRES MODIFICATION =====");
        System.out.println("Nouveau nom : " + unMedicament.getNomcommerciale());
        System.out.println("Nouveau prix : " + unMedicament.getPrixechantillon());

        System.out.println("\nFin du test.");
    }
}
