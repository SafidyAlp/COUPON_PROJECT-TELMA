package mg.telma.coupon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import mg.telma.coupon.model.Pays;
import mg.telma.coupon.repository.PaysRepository;
import mg.telma.coupon.service.PaysService;


@Controller
public class PaysController {


	@Autowired
	private PaysRepository paysRepository;
	@Autowired
	private PaysService paysService;

	@PostMapping("/ajoutPays")
	public  Object ajoutPays(@ModelAttribute Pays pays) {
		 paysService.ajoutPays(pays);
		 return "redirect:/toutPays";
	}
	@GetMapping("/addPays")
	public String addPays() {
		return "/Entity/add";
	}
	@GetMapping("/toutPays")
	public String tablePays(Model model ) {
		Iterable<Pays> pays = paysRepository.findAll();
		model.addAttribute("pays", pays);
		return"/Entity/table";
	}
}
