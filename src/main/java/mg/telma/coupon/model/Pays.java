package mg.telma.coupon.model;

import javax.validation.constraints.Size;

import jakarta.persistence.*;

@Entity
public class Pays {
	@Id
	@Size(max = 4)
	private Long codePays;

	@Size(max = 20)
	private String nomPays;

	@Size(max = 10)
	private String status;

	public Long getCodePays() {
		return codePays;
	}

	public void setCodePays(Long codePays) {
		this.codePays = codePays;
	}

	public String getNomPays() {
		return nomPays;
	}

	public void setNomPays(String nomPays) {
		this.nomPays = nomPays;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}



}
