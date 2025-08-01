package mg.telma.coupon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import mg.telma.coupon.model.Coupon;
import mg.telma.coupon.repository.CouponRepository;
import mg.telma.coupon.service.CouponService;

@Controller
public class CouponController {

	@Autowired
	private CouponRepository couponRepository;
	@Autowired
	private CouponService couponService;

	@GetMapping("/c0uP0n5-XyZqRtV1-ExTeNdEd")
	public String listCoupons(Model model) {
		List<Coupon> coupons = couponRepository.findAllByOrderByDateExpirerCouponDesc();
		couponService.majAutoCoupon();
		model.addAttribute("coupons", coupons);
		return "/User/couponList";
	}

	@GetMapping("/afficherCoupon/{path}")
	public String afficherCoupon(@PathVariable("path") String path, Model model) {
		Coupon coupon = couponRepository.findByPath(path);
		model.addAttribute("coupon", coupon);
		return "/User/coupon";
	}

	@GetMapping("/suppCoupon/{id}")
	public String suppCoupon(@PathVariable("id") Long id) {
		couponService.supprimerCoupon(id);
		return "redirect:/c0uP0n5-XyZqRtV1-ExTeNdEd";
	}

	@GetMapping("/editCoupon/{path}")
	public String formEditCoupon(@PathVariable("path") String path,
			@RequestParam(name = "userName", required = false) String userName, Model model) {
		Coupon coupon = couponRepository.findByPath(path);
		model.addAttribute("coupon", coupon);
		model.addAttribute("userName", userName);
		return "/User/edit";
	}

	@PostMapping("/modifierCoupon")
	public String editCoupon(@RequestParam("id") Long id, @RequestParam("status") String status,
			@ModelAttribute Coupon coupon, Model model) {
		coupon.setPath(coupon.getPath());
		coupon.setStatus(status);
		couponService.updateCoupon(id, coupon);
		return "redirect:/c0uP0n5-XyZqRtV1-ExTeNdEd";
	}
	@PostMapping("/ajouterCoupon")
	@ResponseBody
	private Object addCoupon(@ModelAttribute Coupon coupon) {
		coupon.setPath(coupon.getPath());
		couponService.addCoupon(coupon);
		return "Coupon enregistrer";
	}

	@GetMapping("/couponForm")
	public String formCoupon(Model  model ) {
		return"/Entity/addC";
	}

}
