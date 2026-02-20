package kr.co.sist.day0123;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0123")
@Controller
public class CryptController {
	//문자열 의존성 주입
	@Value("${user.crypto.key}")
	private String key;
	@Value("${user.crypto.salt}")
	private String salt;
	
	@GetMapping("/bcrypt")
	public String passwordBCrypt(Model model) {
		//1. 생성
		BCryptPasswordEncoder bpe = new BCryptPasswordEncoder();
		String password = "test1234";
		
		System.out.println("원본 비밀번호: " + password);
		
		String bc1 = bpe.encode(password);
		String bc2 = bpe.encode(password);
		
		System.out.println("----1. " + bc1);
		System.out.println("----2. " + bc2);
		System.out.println(bc1.equals(bc2));
		
		System.out.println(bpe.matches(password, bc1));
		
		//암호화와 복호화
		System.out.println(key);
		System.out.println(salt);
		
		//암호화
		String name="민병조";
		
		//키와 salt를 넣어서 암, 복호화 수행 객체 얻기
		TextEncryptor te = Encryptors.text(key, salt);
		
		String cipherText = te.encrypt(name);
		String plainText = te.decrypt(cipherText);
		
		System.out.println(cipherText);
		System.out.println(plainText);
		
		model.addAttribute("bc1", bc1);
		model.addAttribute("bc2", bc2);
		
		return "day0123/bcrypt";
	}
}
