package mg.telma.coupon.security;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import mg.telma.coupon.service.MailService;

@Controller
public class Ucontroller{

	@Autowired
	private Urepo urepo;

	@Autowired
	private Uservice uservice;
	
	@Autowired
	private MailService mailService;

	@GetMapping("/")
	public String acceuil() {
		return "/Security/Login";
	}

	@GetMapping("/form")
	public String form() {
		return "/Security/addUser";
	}

	@PostMapping("/addUser")
	public String addUser(@ModelAttribute User user, Model model) {
		User u = urepo.findByUserName(user.getUserName());
		User num = urepo.findByNumber(user.getNumber());
		if (num == null) {
			if (u == null) {
				uservice.addUser(user);
				model.addAttribute("user", user);
				return "/Security/modal";
			} else {
				model.addAttribute("login", "User Name exist please change");
				return "/Security/Login";
			}
		} else {
			model.addAttribute("number", "The number has already had an account");
			return "/Security/addUser";
		}

	}

	@PostMapping("/login")
	public String login(@ModelAttribute User u, Model model) {
		uservice.admin();
		User user = urepo.findByUserName(u.getUserName());

		if (user == null) {
			model.addAttribute("login", "User not found");
			return "/Security/Login";
		}
		if (BCrypt.checkpw(u.getPassword(), user.getPassword())) {
			if (user.isStatus()) {
				return "redirect:/c0uP0n5-XyZqRtV1-ExTeNdEd";
			} else {
				model.addAttribute("account", "your account is not yet authorized");
				return "/Security/Login";
			}
		} else {
			model.addAttribute("pass", "Wrong password");
			return "/Security/Login";
		}
	}

	@GetMapping("/adminLog")
	public String adminLog(@ModelAttribute User admin, Model model) {
		uservice.admin();
		User user = urepo.findByUserName(admin.getUserName());

		if (user == null) {
			model.addAttribute("login", "Admin not found");
			return "/Security/Admin";
		} else if (BCrypt.checkpw(admin.getPassword(), user.getPassword())) {
			if ("Admin".equalsIgnoreCase(user.getRoles())) {
				return "redirect:/u7t8re2-l7ir785Esft";
			} else {
				model.addAttribute("login", "Your account is not an admin");
				return "/Security/Admin";
			}
		} else {
			model.addAttribute("pass", "Wrong password");
			return "/Security/Admin";
		}
	}

	@GetMapping("/u7t8re2-l7ir785Esft")
	public String UList(Model model) {
		uservice.admin();
		List<User> list = (List<User>) urepo.findAll();
		model.addAttribute("user", list);
		return "/Security/userList";
	}

	@GetMapping("/logAdmin")
	public String logAdmin() {
		return "/Security/Admin";
	}


@GetMapping("/active/{id}")
public String active(@PathVariable("id") Long id) {
    User user = urepo.findById(id).orElse(null);
    if (user != null) {
        user.setStatus(true);
        urepo.save(user);
        mailService.envoyerMailActivation(user); // ✅ Envoi du mail
    }
    return "redirect:/u7t8re2-l7ir785Esft";
}

@GetMapping("/deleteUser/{id}")
public String deleteUser(@PathVariable("id") Long id) {
    User user = urepo.findById(id).orElse(null);
    if (user != null) {
        user.setStatus(false);
        urepo.save(user);
        mailService.envoyerMailActivation(user); // ✅ Envoi du mail
    }
    return "redirect:/u7t8re2-l7ir785Esft";
}
}
