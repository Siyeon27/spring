package kr.co.sist.ajax;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/ajax")
@Controller
public class AjaxController {
	@Autowired
	private AjaxService as;
	
	@ResponseBody
	@GetMapping("/searchAllDept")
	public String searchAllDept() {
		return as.searchAllDept();
	}//searchAllDept
	
	@ResponseBody
	@GetMapping("/searchEmpInDept")
	public String searchEmpInDept(@RequestParam(defaultValue = "10") int deptno) {
		return as.searchEmpInDept(deptno);
	}//searchEmpInDept
}
