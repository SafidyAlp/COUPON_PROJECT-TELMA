package mg.telma.coupon.repository;

import org.springframework.data.repository.CrudRepository;

import mg.telma.coupon.model.Initiateur;


public interface InitiateurRepository extends CrudRepository<Initiateur, String>{

	Initiateur findByCinInitiateur(String cinInitiateur);
}
