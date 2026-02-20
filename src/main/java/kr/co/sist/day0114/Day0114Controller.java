package kr.co.sist.day0114;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import kr.co.sist.SpringThymeleafApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@RequestMapping("/day0114")
@Controller
public class Day0114Controller {

    private final SpringThymeleafApplication springThymeleafApplication;

    Day0114Controller(SpringThymeleafApplication springThymeleafApplication) {
        this.springThymeleafApplication = springThymeleafApplication;
    }
	@GetMapping("/link")
	public String link(Model model) {
		model.addAttribute("link", "/day0113/useText");
		model.addAttribute("name", "민병조");
		model.addAttribute("linkData",
				new LinkDTO("/day0114/testParam2","박제영","서울시 동작구", "정보 전달",
						"/common/images/img_1.jpg", "img_1.jpg", 25));
		
		return "/day0114/result";
	}//link
	
	@GetMapping("/testParam")
	public String param(String name) {
		System.out.println("입력값: "+ name);
		
		return "/day0114/result";
	}//param
	
	@GetMapping("/operator")
	public String operator(Model model) {
		String name=null;
		
		if(new Random().nextBoolean()) {
			name="민병조";
		}
		
		model.addAttribute("name", name);
		model.addAttribute("age", 20);
		model.addAttribute("score", 90);
		
		List<String> nameList = new ArrayList<String>();
		
		if(new Random().nextBoolean()) {
			nameList.add("민병조");
			nameList.add("민병조2");
			nameList.add("민병조3");
		}
		
		model.addAttribute("list", nameList);
		
		return "/day0114/operResult";
	}//operator
	
	@GetMapping("/useIf")
	public String useIf(Model model) {
		String name=null;
		
		if(new Random().nextBoolean()) {
			name="민병조";
		}
		
		model.addAttribute("name", name);
		
		RoleDTO rDTO = new RoleDTO();
		
		rDTO.setRole("GUEST");
		rDTO.setUserName("익명");
		
		int flag = new Random().nextInt(3);
		
		if(flag == 0) {
			rDTO.setRole("ADMIN");
			rDTO.setUserName("관리자");
		} else if(flag == 1) {
			rDTO.setRole("USER");
			rDTO.setUserName("사용자");
		}//end else
		
		model.addAttribute("role", rDTO);
		
		return "/day0114/ifResult";
	}//useIf
}
