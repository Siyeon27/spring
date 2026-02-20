package kr.co.sist.emp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/emp")
@Controller
public class EmpController {
	@Autowired
	private EmpService es;
	
	@GetMapping("/searchAllEmp")
	public String searchAllEmp(Model model) {
		List<EmpDomain> list = es.searchAllEmp();
		
		model.addAttribute("empList", list);
		
		return "/emp/searchAllEmp";
	}
	
	@PostMapping("/searchDeptEmp")
	public String searchDeptEmp(Model model, @RequestParam(defaultValue="10") int deptno) {
		List<EmpDomain> list = es.searchDeptEmp(deptno);
		
		model.addAttribute("empList", list);
		
		return "/emp/searchDeptEmp";
	}
	
	@PostMapping("/addEmp")
	public String addEmp(Model model, EmpDTO eDTO) {
		boolean flag = es.addEmp(eDTO);
		
		model.addAttribute("result", flag);
		
		return "/emp/addEmpResult";
	}
}
