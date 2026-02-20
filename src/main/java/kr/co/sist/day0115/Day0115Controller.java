package kr.co.sist.day0115;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.co.sist.day0113.FileDTO;

@RequestMapping("/day0115")
@Controller
public class Day0115Controller {
	@GetMapping("/useEach")
	public String useEach(Model model) {
		List<String> list = new ArrayList<String>();
		
		if(new Random().nextBoolean()) {
			list.add("JavaSE");
			list.add("Oracle DBMS");
			list.add("JDBC");
			list.add("HTML/CSS/JS");
			list.add("jQuery");
			list.add("Servlet/JSP");
			list.add("JSON/XML");
			list.add("MyBatis");
			list.add("Spring MVC");
		}
		
		List<FileDTO> fileList = new ArrayList<FileDTO>();
		
		fileList.add(new FileDTO("민병조", "워낭소리", 25));
		fileList.add(new FileDTO("박제영", "러브레터", 25));
		fileList.add(new FileDTO("임성우", "귀멸의 칼날", 26));
		fileList.add(new FileDTO("남지우", "악마를 보았다", 25));
		
		model.addAttribute("subjectList", list);
		model.addAttribute("fileList", fileList);
		
		return "/day0115/useEach";
	}//useEach
	
	@GetMapping("/useChecked")
	public String useChecked(Model model) {
		String gender = "F";
		
		if(new Random().nextBoolean()) {
			gender = "M";
		}//end if
		
		model.addAttribute("gender", gender);
		
		MemberDomain md = new MemberDomain();
		
		md.setName("민병조");
		md.setGender("남자");
		md.setHobby(new String[] {"등산", "독서", "영화감상"});
		
		model.addAttribute("memberDomain", md);
		
		return "/day0115/useChecked";
	}//useChecked
	
	@GetMapping("/useBlock")
	public String useBlock(Model model) {
		String name = null;
		
		if(new Random().nextBoolean()) {
			name = "민병조";
		}//end if
		
		List<FileDTO> fileList = new ArrayList<FileDTO>();
		
		fileList.add(new FileDTO("민병조", "워낭소리", 25));
		fileList.add(new FileDTO("박제영", "러브레터", 25));
		fileList.add(new FileDTO("임성우", "귀멸의 칼날", 26));
		fileList.add(new FileDTO("남지우", "악마를 보았다", 25));
		
		model.addAttribute("fileList", fileList);
		model.addAttribute("name", name);
		
		
		return "/day0115/useBlock";
	}//useBlock
	
	@GetMapping("/useFragments")
	public String useFragments(Model model) {
		return "/day0115/useFragments";
	}//useFragments
	
	@GetMapping("/useFragments2")
	public String useFragments2(Model model) {
		String name = null;
		
		if(new Random().nextBoolean()) {
			name = "민병조";
		}//end if
		
		model.addAttribute("name", name);
		
		return "/day0115/useFragments2";
	}//useFragments2
}//class
