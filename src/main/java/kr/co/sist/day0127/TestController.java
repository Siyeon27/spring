package kr.co.sist.day0127;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {
	@GetMapping("/")
	public String hello(Model model) {
		System.out.println("hello method 호출");
		model.addAttribute("msg", "오늘은 화요일입니다");
		
		return "day0127/hello";
	}//hello
	
	@GetMapping("/helloMsg")
	public String helloMsg(Model model) {
		System.out.println("helloMsg method 호출");
		model.addAttribute("msg", "내일은 수요일입니다");
		
		return "day0127/hello2";
	}//helloMsg
}
