package src.gsb.modele;

public class Medicaments {
	protected String depotlegal ;
	protected String nomcommerciale;
	protected String composition;
	protected String effets;
	protected String contreindication;
	protected Float prixechantillon;
	protected String codefamille;
	protected String libfamille;
	/**
	 * @param depotlégal
	 * @param nomcommerciale
	 * @param composition
	 * @param effets
	 * @param contreindication
	 * @param codefamille
	 * @param libfamille
	 */
	public Medicaments(String depotlegal, String nomcommerciale, String composition, String effets, String contreindication, Float prixechantillon, String codefamille, String libfamille) {
		this.depotlegal = depotlegal;
		this.nomcommerciale = nomcommerciale;
		this.composition = composition;
		this.effets = effets;
		this.contreindication=contreindication;
		this.prixechantillon = prixechantillon;
		this.codefamille = codefamille;
		this.libfamille = libfamille;
	}

	/**
	 * @return Renvoie codeMed.
	 */
	public String getDepotlegal() {
		return depotlegal;
	}
	/**
	 * @param codeMed codeMed à définir.
	 */
	public void setDepotlegal(String depotlegal) {
		this.depotlegal = depotlegal;
	}
	/**
	 * @return Renvoie nom.
	 */
	public String getNomcommerciale() {
		return nomcommerciale;
	}
	/**
	 * @param nom nom à définir.
	 */
	public void setNomcommerciale(String nomcommerciale) {
		this.nomcommerciale = nomcommerciale;
	}
	/**
	 * @return Renvoie prenom.
	 */
	public String getComposition() {
		return composition;
	}
	/**
	 * @param prenom prenom à définir.
	 */
	public void setComposition(String composition) {
		this.composition = composition;
	}
	/**
	 * @return Renvoie .
	 */
	public String getEffets() {
		return effets;
	}
	/**
	 * @param adresse adresse à définir.
	 */
	public void setEffets(String effets) {
		this.effets = effets;
	}
	
	/**
	 * @return Renvoie telephone.
	 */
	public String getContreindication() {
		return contreindication;
	}
	/**
	 * @param telephone telephone à définir.
	 */
	public void setContreindication(String contreindication) {
		this.contreindication = contreindication;
	}
	
	/**
	 * @return Renvoie prixechantillon.
	 */
	public Float getPrixechantillon() {
	    return prixechantillon;
	}

	/**
	 * @param prixechantillon prixechantillon à définir.
	 */
	public void setPrixechantillon(Float prixechantillon) {
	    this.prixechantillon = prixechantillon;
	}
	
	/**
	 * @return Renvoie potentiel.
	 */
	public String getCodefamille() {
		return codefamille;
	}
	/**
	 * @param potentiel potentiel à définir.
	 */
	public void setCodefamille(String codefamille) {
		this.codefamille = codefamille;
	}
	/**
	 * @return Renvoie specialite.
	 */
	public String getLibfamille() {
		return libfamille;
	}
	/**
	 * @param specialite specialite à définir.
	 */
	public void setLibfamille(String libfamille) {
		this.libfamille = libfamille;
	}
	
}
