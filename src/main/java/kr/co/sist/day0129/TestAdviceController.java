package kr.co.sist.day0129;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0129")
@Controller
public class TestAdviceController {
	@Autowired
	private TestService ts;
	
	@GetMapping("/afterReturning")
	public String afterReturning() {
		boolean flag = ts.add();
		
		System.out.println("Controller: " + flag);
		
		return "/day0128/hello";
	}
	
	@GetMapping("/afterReturning2")
	public String afterReturning2() {
		String msg = ts.search();
		
		System.out.println("Controller: " + msg);
		
		return "/day0128/hello";
	}
	
	@GetMapping("/afterReturning3")
	public String afterReturning3() {
		TestDomain td = ts.searchDomain();
		
		System.out.println("Controller: " + td);
		
		return "/day0128/hello";
	}
	
	@GetMapping("/around")
	public String around() {
		TestDomain td = ts.searchDomain2();
		
		System.out.println("Controller: " + td);
		
		return "/day0128/hello";
	}
	
	@GetMapping("/afterThrowing")
	public String afterThrowing() {
		TestDomain td = ts.searchDomain3();
		
		System.out.println("Controller: " + td);
		
		return "/day0128/hello";
	}
	
	@GetMapping("/arguments")
	public String arguments() {
		boolean flag = ts.add("민병조", 25);
		
		System.out.println("Controller: " + flag);
		
		return "/day0128/hello";
	}
	
	@GetMapping("/arguments2")
	public String arguments2(TestDTO testDTO) {
		boolean flag = ts.add(testDTO);
		
		System.out.println("Controller: " + flag);
		
		return "/day0128/hello";
	}
}
