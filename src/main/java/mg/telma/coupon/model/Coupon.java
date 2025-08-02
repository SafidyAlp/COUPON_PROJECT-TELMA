package mg.telma.coupon.model;
import java.util.Date;
import java.util.UUID;

import javax.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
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


	public void setPath(String path) {
		String uuid = UUID.randomUUID().toString();
        String codeCouponSubstring = getCodeCoupon().substring(0, Math.min(getCodeCoupon().length(), 5));
        String montantCouponSubstring = String.valueOf(getMontantCoupon()).substring(0, Math.min(String.valueOf(getMontantCoupon()).length(), 5));
        String statusSubstring = getStatus().substring(0, Math.min(getStatus().length(), 5));

		this.path = codeCouponSubstring + montantCouponSubstring + statusSubstring + uuid;
	}


}
