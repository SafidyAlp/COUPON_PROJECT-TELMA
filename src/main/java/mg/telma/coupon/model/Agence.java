package mg.telma.coupon.model;

import javax.validation.constraints.Size;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Agence {
	@Id
	@Size(max = 20)
	private String idAgence;

	@Size(max = 30)
	private String addressAgence;
	@Size(max = 20)
	private String nomAgence;
	@Size(max = 10)
	private String statutA;
	@ManyToOne
	@JoinColumn(name = "codePays")
	private Pays pays;

	public String getIdAgence() {
		return idAgence;
	}

	public void setIdAgence(String idAgence) {
		this.idAgence = idAgence;
	}

	public String getAddressAgence() {
		return addressAgence;
	}

	public void setAddressAgence(String addressAgence) {
		this.addressAgence = addressAgence;
	}

	public String getNomAgence() {
		return nomAgence;
	}

	public void setNomAgence(String nomAgence) {
		this.nomAgence = nomAgence;
	}

	public Pays getPays() {
		return pays;
	}

	public void setPays(Pays pays) {
		this.pays = pays;
	}

	public String getStatutA() {
		return statutA;
	}

	public void  setStatutA(String statutA) {
		this.statutA = statutA;
	}


}
