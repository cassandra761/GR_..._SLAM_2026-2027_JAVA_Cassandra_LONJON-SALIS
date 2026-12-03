
package src.gsb.modele;

public class Famille {

    private String codeFamille;
    private String libelle;

    public Famille(String codeFamille, String libelle) {
        this.codeFamille = codeFamille;
        this.libelle = libelle;
    }

    public String getCodeFamille() {
        return codeFamille;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return codeFamille + " - " + libelle;
    }
}
