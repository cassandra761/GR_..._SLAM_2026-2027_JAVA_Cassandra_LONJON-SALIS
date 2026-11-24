
package src.gsb.tests;

import src.gsb.modele.Visiteur;
import src.gsb.modele.Localite;

public class VisiteurTest {

    public static void main(String[] args) {

        // Création d'une localité
        Localite uneLocalite = new Localite("75000", "Paris");

        // Création d'un visiteur
        Visiteur unVisiteur = new Visiteur(
            "V001",
            "Dupont",
            "Jean",
            "jdupont",
            "motdepasse123",
            "15 rue de Paris",
            uneLocalite,
            "0612345678",
            "2024-01-15",
            1500,
            "U001",
            "Unité commerciale Paris"
        );

        System.out.println("===== TEST VISITEUR =====");
        System.out.println("Matricule : " + unVisiteur.getMatricule());
        System.out.println("Nom : " + unVisiteur.getNom());
        System.out.println("Prénom : " + unVisiteur.getPrenom());
        System.out.println("Login : " + unVisiteur.getLogin());
        System.out.println("Mot de passe : " + unVisiteur.getMdp());
        System.out.println("Adresse : " + unVisiteur.getAdresse());
        System.out.println("Code postal : " + unVisiteur.getLaLocalite().getCodePostal());
        System.out.println("Ville : " + unVisiteur.getLaLocalite().getVille());
        System.out.println("Téléphone : " + unVisiteur.getTelephone());
        System.out.println("Date d'entrée : " + unVisiteur.getDateEntree());
        System.out.println("Prime : " + unVisiteur.getPrime());
        System.out.println("Code unité : " + unVisiteur.getCodeUnite());
        System.out.println("Nom unité : " + unVisiteur.getNomUnite());

        // Test des setters
        unVisiteur.setNom("Martin");
        unVisiteur.setPrime(2000);

        System.out.println("\n===== APRES MODIFICATION =====");
        System.out.println("Nouveau nom : " + unVisiteur.getNom());
        System.out.println("Nouvelle prime : " + unVisiteur.getPrime());

        System.out.println("\nFin du test.");
    }
}
