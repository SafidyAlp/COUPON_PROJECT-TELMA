package mg.telma.coupon.security;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface Urepo extends CrudRepository<User, Long>{

	User findByUserName(String userName);

	List<User> findByRolesIgnoreCase(String role);

	User findByNumber(String number);

}
