package mg.telma.coupon.model;

import javax.validation.constraints.Size;

import jakarta.persistence.*;

@Entity
public class Initiateur {
	@Id
	@Size(max = 15)
	private String cinInitiateur;

	@Size(max = 20)
	private String nomInitiateur;
	@Size(max = 30)
	private String prenomInitiateur;

	public String getCinInitiateur() {
		return cinInitiateur;
	}

	public void setCinInitiateur(String cinInitiateur) {
		this.cinInitiateur = cinInitiateur;
	}

	public String getNomInitiateur() {
		return nomInitiateur;
	}

	public void setNomInitiateur(String nomInitiateur) {
		this.nomInitiateur = nomInitiateur;
	}

	public String getPrenomInitiateur() {
		return prenomInitiateur;
	}

	public void setPrenomInitiateur(String prenomInitiateur) {
		this.prenomInitiateur = prenomInitiateur;
	}

}
