package kr.co.sist.day0108;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RedirectController {
	@GetMapping("/redirect")
	public String redirect() {
		return "redirect:/get";
	}
}//class
