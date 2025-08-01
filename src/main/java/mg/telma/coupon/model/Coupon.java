package mg.telma.coupon.model;
import java.util.Date;
import java.util.UUID;

import javax.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
@Entity
public class Coupon {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Size(max = 12)
	private String codeCoupon;

	@Size(max = 12)
	private Long montantCoupon;

	private String path;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date dateExpirerCoupon;

	@Size(max = 10)
	private String status;

	private String initiateur;

	private String destinataire;

	private Boolean expired;


	public Boolean getExpired() {
		return expired;
	}

	public void setExpired(Boolean expired) {
		this.expired = expired;
	}

	public String getPath() {
		return this.path;
    }

	public void setPath(String path) {
		String uuid = UUID.randomUUID().toString();
        String codeCouponSubstring = getCodeCoupon().substring(0, Math.min(getCodeCoupon().length(), 5));
        String montantCouponSubstring = String.valueOf(getMontantCoupon()).substring(0, Math.min(String.valueOf(getMontantCoupon()).length(), 5));
        String statusSubstring = getStatus().substring(0, Math.min(getStatus().length(), 5));

		this.path = codeCouponSubstring + montantCouponSubstring + statusSubstring + uuid;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodeCoupon() {
		return codeCoupon;
	}

	public void setCodeCoupon(String codeCoupon) {
		this.codeCoupon = codeCoupon;
	}

	public Long getMontantCoupon() {
		return montantCoupon;
	}

	public void setMontantCoupon(Long montantCoupon) {
		this.montantCoupon = montantCoupon;
	}

	public Date getDateExpirerCoupon() {
		return dateExpirerCoupon;
	}

	public void setDateExpirerCoupon(Date dateExpirerCoupon) {
		this.dateExpirerCoupon = dateExpirerCoupon;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getInitiateur() {
		return initiateur;
	}

	public void setInitiateur(String initiateur) {
		this.initiateur = initiateur;
	}

	public String getDestinataire() {
		return destinataire;
	}

	public void setDestinataire(String destinataire) {
		this.destinataire = destinataire;
	}
	


}
