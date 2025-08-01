package mg.telma.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mg.telma.coupon.model.Pays;


public interface PaysRepository extends JpaRepository<Pays, Long> {

	Pays findByCodePays(Long long1);

}
