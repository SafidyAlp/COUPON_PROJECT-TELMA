package mg.telma.coupon.security;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Uservice {

	@Autowired
	private Urepo urepo;


	public User addUser(User user) {
		String salt = BCrypt.gensalt();
        String password = user.getPassword();

        String hashedPassword = BCrypt.hashpw(password, salt);
        user.setPassword(hashedPassword);
        user.setStatus(false);
        user.setRoles("user");

        admin();
        return urepo.save(user);
    }
	public void admin() {
		List<User> admins = urepo.findByRolesIgnoreCase("ADMIN");
		for (User admin : admins) {
		    admin.setStatus(true);
		    urepo.save(admin);
		}

	}
}
