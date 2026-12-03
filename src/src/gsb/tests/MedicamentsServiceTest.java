package src.gsb.tests;

import src.gsb.modele.Medicaments;
import src.gsb.service.MedicamentsService;

public class MedicamentsServiceTest {

    public static void main(String[] args) {

        Medicaments unMedicaments =
                MedicamentsService.rechercherMedicaments("3MYC7");

        System.out.println(unMedicaments.getDepotlegal());
        System.out.println(unMedicaments.getNomcommerciale());
        System.out.println(unMedicaments.getComposition());
        System.out.println(unMedicaments.getEffets());
        System.out.println(unMedicaments.getPrixechantillon());
        System.out.println(unMedicaments.getContreindication());
        System.out.println(unMedicaments.getCodefamille());
        System.out.println(unMedicaments.getLibfamille());
    }
}