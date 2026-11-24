package src.gsb.tests;

import src.gsb.modele.Localite;

public class LocaliteTest {

    public static void main(String[] args) {

        // Création d'une localité
        Localite uneLocalite = new Localite("46000", "Cahors");

        // Affichage des informations

        System.out.println("Code postal : " + uneLocalite.getCodePostal());
        System.out.println("Ville : " + uneLocalite.getVille());

        // Modification des informations
        uneLocalite.setCodePostal("75000");
        uneLocalite.setVille("Paris");

        System.out.println("Code postal : " + uneLocalite.getCodePostal());
        System.out.println("Ville : " + uneLocalite.getVille());

        System.out.println("\nFin du test.");
    }
}
