package mg.telma.coupon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import mg.telma.coupon.model.Initiateur;
import mg.telma.coupon.service.InitiateurService;


@Controller
public class InitiateurController {
	@Autowired
	private InitiateurService initiateurService;

	@PostMapping("/ajoutInitiateur")
	public String ajoutInitiateur(@ModelAttribute Initiateur initiateur) {
		  initiateurService.ajoutInitiateur(initiateur);
		  return "redirect:/toutInitiateur";
	}

	@GetMapping("/toutInitiateur")
	public String toutInitiateur(Model  model ){
		 Iterable<Initiateur> initi = initiateurService.toutInitiateur();
		 model.addAttribute("initi", initi);
		 return"/Entity/tableS";
	}

	@GetMapping("/initForm")
	public String formInitiateur(Model  model ){
		return"/Entity/addS";
	}
}
