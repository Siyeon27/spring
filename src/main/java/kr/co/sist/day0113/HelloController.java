package kr.co.sist.day0113;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0113")
@Controller
public class HelloController {

	@GetMapping("/hello")
	public String hello(Model model) {
		model.addAttribute("name", "민병조");
		model.addAttribute("age", 25);
		
		return "/day0113/hello";
	}
	
	@GetMapping("/useText")
	public String useText(Model model) {
		model.addAttribute("data", "<strong>민병조</strong>");
		
		model.addAttribute("name", "민병조");
		model.addAttribute("age", 24);
		model.addAttribute("addr", "경기도 의정부시");
		
		model.addAttribute("fDTO", new FileDTO("박제영","Test.java",26));
		
		
		return "/day0113/useText";
	}
	
}//class
