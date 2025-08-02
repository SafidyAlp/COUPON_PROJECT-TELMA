package mg.telma.coupon.security;

import java.util.List;

import java.util.ArrayList;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mg.telma.coupon.service.MailService;

@Service
public class Uservice {

    @Autowired
    private Urepo urepo;

    @Autowired
    private MailService mailService;

    public User addUser(User user) {
        String salt = BCrypt.gensalt();
        String password = user.getPassword();

        String hashedPassword = BCrypt.hashpw(password, salt);
        user.setPassword(hashedPassword);
        user.setStatus(false);
        user.setRoles("user");

        User savedUser = urepo.save(user);

        List<User> admins = urepo.findByRolesIgnoreCase("ADMIN");
        List<String> adminEmails = new ArrayList<>();

        for (User admin : admins) {
            if (admin.getEmail() != null && !admin.getEmail().isEmpty()) {
                adminEmails.add(admin.getEmail());
            }
        }

        mailService.sendMail(adminEmails, savedUser);


        // Activation des admins (optionnel, selon ta logique)
        admin();

        return savedUser;
    }

    public void admin() {
        List<User> admins = urepo.findByRolesIgnoreCase("ADMIN");
        for (User admin : admins) {
            admin.setStatus(true);
            urepo.save(admin);
        }
    }
}
