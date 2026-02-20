package kr.co.sist.member;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/member")
@Controller
public class MemberController {
	@Autowired
	private MemberService ms;
	
	@GetMapping("/joinFrm")
	public String joinFrm() {
		
		
		return "member/joinFrm";
	}
	
	@PostMapping("/joinProcess")
	public String joinProcess(MemberDTO mDTO, Model model) {
//		String viewPage = "/member/joinProcess";
		
		//파라미터 검증
		boolean flag = ms.addMember(mDTO);
		
//		if(!flag) {
//			viewPage = "/member/idDupResult";
//		}
		
		model.addAttribute("memberResult", flag);
		
		return "member/joinProcess";
	}//joinProcess
	
	@GetMapping("/searchMember")
	public String searchMember(@RequestParam(defaultValue = "G") String role, Model model) {
		//파라미터 검증
		
		List<MemberDomain> list = ms.searchAllMember(role);
		
		model.addAttribute("memberList", list);
		
		return "member/searchMember";
	}//searchMember
}
