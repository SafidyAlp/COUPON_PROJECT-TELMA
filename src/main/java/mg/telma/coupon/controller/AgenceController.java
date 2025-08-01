package mg.telma.coupon.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import mg.telma.coupon.model.Agence;
import mg.telma.coupon.model.Pays;
import mg.telma.coupon.repository.PaysRepository;
import mg.telma.coupon.service.AgencyService;


@Controller
public class AgenceController {

	@Autowired
	private AgencyService agenceService;

	@Autowired
	private PaysRepository paysRepository ;


	@PostMapping("/ajoutAgence")
	public Object ajoutAgence(@ModelAttribute Agence agence) {
		 agenceService.ajoutAgence(agence);
		 return"redirect:/toutAgences";
	}
	@GetMapping("/toutAgences")
	public String toutAgences(Model model ) {
		Iterable<Agence> agence = agenceService.toutAgences();
		model.addAttribute("agenceList", agence);
		return"/Entity/tableA";
	}

	@GetMapping("/agenceForm")
	public String agenceForm(Model  model ) {
		List<Pays> paysA = paysRepository.findAll();
		model.addAttribute("paysA", paysA);
		return"/Entity/addA";
	}


}
