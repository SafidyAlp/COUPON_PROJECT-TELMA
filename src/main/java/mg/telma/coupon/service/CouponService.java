package mg.telma.coupon.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import mg.telma.coupon.model.Coupon;
import mg.telma.coupon.repository.CouponRepository;

@Service
public class CouponService {

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	private CouponRepository couponRepository;

	public Object addCoupon(Coupon coupon) {
		Coupon C = couponRepository.findByCodeCoupon(coupon.getCodeCoupon());
		if (C == null) {
			coupon.setExpired(false);
			coupon.setStatus("PENDING");
			coupon.setPath(coupon.getPath());
			return couponRepository.save(coupon);
		} else {
			return "Coupon existe";
		}

	}

	@Scheduled(cron = "0 0 0 * * ?")
	public void majAutoCoupon() {
		LocalDate aujourdHui = LocalDate.now();
		List<Coupon> coupons = (List<Coupon>) couponRepository.findAll();
		for (Coupon coupon : coupons) {
			LocalDate dateExpiration = coupon.getDateExpirerCoupon()
					.toInstant()
					.atZone(ZoneId.systemDefault())
					.toLocalDate();
			if (aujourdHui.isAfter(dateExpiration)) {
				coupon.setExpired(true);
			} else {
				coupon.setExpired(false);
			}
		}
		couponRepository.saveAll(coupons);
	}

	public void supprimerCoupon(final Long id) {
		Coupon coupon = couponRepository.findById(id).get();
		coupon.setStatus("CANCELED");
		couponRepository.save(coupon);
	}

	public Coupon updateCoupon(Long id, Coupon updatedCoupon) {
		Coupon existingCoupon = couponRepository.findById(id).get();
		existingCoupon.setCodeCoupon(updatedCoupon.getCodeCoupon());
		existingCoupon.setPath(updatedCoupon.getPath());
		existingCoupon.setMontantCoupon(updatedCoupon.getMontantCoupon());
		existingCoupon.setDateExpirerCoupon(updatedCoupon.getDateExpirerCoupon());
		existingCoupon.setExpired(updatedCoupon.getExpired());
		existingCoupon.setInitiateur(updatedCoupon.getInitiateur());
		existingCoupon.setDestinataire(updatedCoupon.getDestinataire());
		existingCoupon.setStatus(updatedCoupon.getStatus());
		majAutoCoupon();
		return couponRepository.save(existingCoupon);
	}
}
