package kr.co.sist.day0116;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0116")
@Controller
public class Day0116Controller {
	@GetMapping("/useJs")
	public String useJs(Model model) {
		model.addAttribute("msg","미세먼지 한가득한 금요일");
		model.addAttribute("name","민병조");
		
		return "/day0116/useJs";
	}//useJs
	
	@PostMapping("/process")
	public String useParam(String num) {
		System.out.println( num );
		
		return "/day0116/useJs";
	}//useJs
}
