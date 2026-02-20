package kr.co.sist.day0107;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/day0107")
@Controller
public class PathController {
	
	
	@GetMapping("/req")
	public String methodA() {
		return "day0107/reqResult";
	}//methodA
	
	@GetMapping("/req2")
	public String methodB() {
		return "day0107/reqResult";
	}//methodB
	
	@GetMapping("/req3")
	public String methodC() {
		return "day0107/reqResult";
	}//methodC
}
