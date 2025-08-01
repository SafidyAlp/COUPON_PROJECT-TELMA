package mg.telma.coupon.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mg.telma.coupon.model.Coupon;


public interface CouponRepository extends JpaRepository<Coupon, Long> {

	Coupon findByCodeCoupon(String codeCoupon);

	List<Coupon> findByStatus(String string);

	List<Coupon> findAllByOrderByDateExpirerCouponDesc();

	Coupon findByPath(String path);

}
