
package src.gsb.tests;

import src.gsb.modele.Medicaments;

public class JUnitMedicaments{

    private static int testsReussis = 0;
    private static int testsEchoues = 0;

    // Méthode pour vérifier les résultats
    public static void verifier(String nomTest, Object attendu, Object obtenu) {

        if (attendu == null && obtenu == null) {
            System.out.println("[REUSSI] " + nomTest);
            testsReussis++;
        }
        else if (attendu != null && attendu.equals(obtenu)) {
            System.out.println("[REUSSI] " + nomTest);
            testsReussis++;
        }
        else {
            System.out.println("[ECHEC] " + nomTest);
            System.out.println("   Attendu : " + attendu);
            System.out.println("   Obtenu : " + obtenu);
            testsEchoues++;
        }
    }

    // Test du constructeur et des getters
    public static void testerConstructeurEtGetters() {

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

        verifier("Getter depotlegal", "MED001", unMedicament.getDepotlegal());
        verifier("Getter nomcommerciale", "Doliprane", unMedicament.getNomcommerciale());
        verifier("Getter composition", "Paracétamol", unMedicament.getComposition());
        verifier("Getter effets", "Soulage la douleur et la fièvre", unMedicament.getEffets());
        verifier("Getter contreindication", "Ne pas dépasser la dose prescrite", unMedicament.getContreindication());
        verifier("Getter prixechantillon", 2.50f, unMedicament.getPrixechantillon());
        verifier("Getter codefamille", "ANA", unMedicament.getCodefamille());
        verifier("Getter libfamille", "Antalgiques", unMedicament.getLibfamille());
    }

    // Test des setters
    public static void testerSetters() {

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

        unMedicament.setDepotlegal("MED002");
        verifier("Setter depotlegal", "MED002", unMedicament.getDepotlegal());

        unMedicament.setNomcommerciale("Nouveau médicament");
        verifier("Setter nomcommerciale", "Nouveau médicament", unMedicament.getNomcommerciale());

        unMedicament.setComposition("Nouvelle composition");
        verifier("Setter composition", "Nouvelle composition", unMedicament.getComposition());

        unMedicament.setEffets("Nouveaux effets");
        verifier("Setter effets", "Nouveaux effets", unMedicament.getEffets());

        unMedicament.setContreindication("Nouvelle contre-indication");
        verifier("Setter contreindication", "Nouvelle contre-indication", unMedicament.getContreindication());

        unMedicament.setPrixechantillon(3.50f);
        verifier("Setter prixechantillon", 3.50f, unMedicament.getPrixechantillon());

        unMedicament.setCodefamille("ANT");
        verifier("Setter codefamille", "ANT", unMedicament.getCodefamille());

        unMedicament.setLibfamille("Autre famille");
        verifier("Setter libfamille", "Autre famille", unMedicament.getLibfamille());
    }

    // Programme principal
    public static void main(String[] args) {

        System.out.println("===== TESTS UNITAIRES MEDICAMENTS =====\n");

        testerConstructeurEtGetters();
        testerSetters();

        System.out.println("\n===== BILAN DES TESTS =====");
        System.out.println("Tests réussis : " + testsReussis);
        System.out.println("Tests échoués : " + testsEchoues);
        System.out.println("Total des tests : " + (testsReussis + testsEchoues));

        if (testsEchoues == 0) {
            System.out.println("\nTous les tests sont réussis !");
        } else {
            System.out.println("\nCertains tests ont échoué.");
        }
    }
}
