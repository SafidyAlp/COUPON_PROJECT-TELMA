package mg.telma.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mg.telma.coupon.model.Agence;


public interface AgenceRepository extends JpaRepository<Agence, String> {

	mg.telma.coupon.model.Agence findByIdAgence (String idAgence);

}
