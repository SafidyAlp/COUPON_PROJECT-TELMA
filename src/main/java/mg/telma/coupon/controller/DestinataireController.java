package mg.telma.coupon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import mg.telma.coupon.model.Destinataire;
import mg.telma.coupon.service.DestinataireService;


@Controller
public class DestinataireController {

	@Autowired
	private DestinataireService destinataireService;

	@PostMapping("/ajoutDestinataire")
	public String ajoutDestinataire( @ModelAttribute Destinataire destinataire) {
		 destinataireService.ajoutDestinataire(destinataire);
		 return"redirect:/toutDestinataire";

	}

	@GetMapping("/toutDestinataire")
	public String toutDestinataire(Model model  ){
		Iterable<Destinataire> desti = destinataireService.toutDestinataire();
		model.addAttribute("desti", desti);
		return "/Entity/tableD";
	}

	@GetMapping("/destiform")
	public String destiform() {
		return "/Entity/addD";
	}
}
