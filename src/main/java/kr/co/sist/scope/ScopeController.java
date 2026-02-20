package kr.co.sist.scope;

import java.io.UnsupportedEncodingException;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0120")
@Controller
public class ScopeController {
	@Value("${user.upload-dir}")
	private String uploadDir;
	@Value("${prog.version}")
	private String version;
	@Value("${prog.date}")
	private String date;
	@Value("${prog.dev}")
	private String devName;
	
	@Autowired
//	private ScopeService ss;
	private ObjectProvider<ScopeService> scopeServiceProvider;
	
	@GetMapping("/useScope")
	public String useScope(Model model, String name, String addr) {
		System.out.println(uploadDir);
		System.out.println(version);
		System.out.println(date);
		
		try {
			System.out.println(new String(devName.getBytes("8859_1"), "UTF-8"));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		
		ScopeService ss = scopeServiceProvider.getObject(); //지연된 조회: 객체가 필요한 순간에 객체를 생성하고 꺼내온다
		
		System.out.println("-----ScopeService 객체의 주소-----" + ss);
		
		ss.setName(name);
		
		//이름은 반드시 입력이 되지만 주소는 입력이 되지 않을 수도 있음
		if(addr != null && !"".equals(addr)) {
			ss.setAddr(addr);
		}
		
		System.out.println(ss.getName() + " / " + ss.getAddr());
		
		ss.setAddr(addr);
		
		model.addAttribute("msg", ss.msg());
		
		return "/day0120/resultDi";
	}
}
