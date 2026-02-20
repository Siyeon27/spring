package kr.co.sist.day0119;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import kr.co.temp.Test2;
import temp.Test;

@Controller
public class MainController {
	@Autowired
	private Test test;
	@Autowired
	private Test2 t2;
	
	@GetMapping("/")
	public String useLoosely() {
		System.out.println("------------" + test.getText());
		System.out.println("------------" + t2.msg());
		
		return "/index";
	}//useLoosely
	
	@GetMapping("/addA")
	public String addCompanyA(MemberDTO mDTO, Model model) {
		Assembly assembly = new Assembly();
		Service service = assembly.getBean("A");
		
		model.addAttribute("msg", service.addMember(mDTO) ? "성공" : "실패");
		
		return "/day0119/addResult";
	}//addCompanyA
	
	@GetMapping("/addB")
	public String addCompanyB(MemberDTO mDTO, Model model) {
		Assembly assembly = new Assembly();
		Service service = assembly.getBean("B");
		
		model.addAttribute("msg", service.addMember(mDTO) ? "성공" : "실패");
		
		return "/day0119/addResult";
	}//addCompanyB
	
	@GetMapping("/searchA")
	public String searchCompanyA(Model model) {
		Assembly assembly = new Assembly();
		Service service = assembly.getBean("A");
		
		model.addAttribute("data", service.searchAllMember());
		
		return "/day0119/searchResult";
	}//searchCompanyA
	
	@GetMapping("/searchB")
	public String searchCompanyB(Model model) {
		Assembly assembly = new Assembly();
		Service service = assembly.getBean("B");
		
		model.addAttribute("data", service.searchAllMember());
		
		return "/day0119/searchResult";
	}//searchCompanyB
}
