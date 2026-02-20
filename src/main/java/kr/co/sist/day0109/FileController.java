package kr.co.sist.day0109;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

@RequestMapping("/day0109")
@Controller
public class FileController {
	
	@Value("${user.upload-dir}")
	private String uploadDir;

	@GetMapping("/uploadFrm")
	public String uploadFrm() {
		return "/day0109/uploadFrm";
	}//uploadFrm
	
	@PostMapping("/uploadFrmProcess")
	public String uploadFrmProcess(
			@RequestParam(value="upFile") MultipartFile mf, 
			FileDTO fDTO, Model model)throws IOException {
		
//			System.out.println( mf.getContentType() );
//			System.out.println( mf.getName() );
//			System.out.println( mf.getOriginalFilename() );
//			System.out.println( mf.getSize() );
//			System.out.println( mf.isEmpty() );
			
			//String fileName=System.currentTimeMillis()+"-"+ mf.getOriginalFilename();
			String fileName=UUID.randomUUID()+"-"+ mf.getOriginalFilename();
			
			
//			File upFile=new File("C:/dev/workspace/spring_mvc/src/main/resources/static/upload/"+fileName);
			File upFile=new File(uploadDir+fileName);
			mf.transferTo(upFile);//파일 업로드를 수행

			//FileDTO에 업로드된 파일명을 설정.
			fDTO.setUpFileName(fileName);
			model.addAttribute("fDTO",fDTO);
			
		return "/day0109/uploadResult";
	}//uploadFrmProcess
	
	@GetMapping("/imgView")
	public String fileView(String img) {
		return "/day0112/imgView";
	}
	
	@ExceptionHandler(IOException.class)
	public ModelAndView exceptionHandle( IOException ie) {
		ModelAndView mav=new ModelAndView();
		
		ie.printStackTrace();
		
		mav.setViewName("/err/500.jsp");
		mav.addObject("msg",ie.getMessage());
		return mav;
	}//exceptionHandle
	
}//class
