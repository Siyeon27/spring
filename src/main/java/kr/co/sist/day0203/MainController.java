package kr.co.sist.day0203;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller //HTML을 Rendering 하는 Controller
public class MainController {
	@GetMapping("/")
	public String main() {
		return "index";
	}//main
	
	@GetMapping("test/user/{userId}/num/{num}")
	public String testPathVariable(@PathVariable String userId, @PathVariable String num) {
		System.out.println("요청 id: " + userId);
		System.out.println("요청 번호: " + num);
		
		return "index";
	}//testPathVariable
}
