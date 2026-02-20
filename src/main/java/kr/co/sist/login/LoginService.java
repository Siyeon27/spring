package kr.co.sist.login;

import java.sql.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
	@Value("${user.crypto.key}")
	private String key;
	@Value("${user.crypto.salt}")
	private String salt;
	
	@Autowired
	private LoginRepository lr;
	
	public LoginVO login(LoginEntity le) {
		LoginVO lVO = null;
		String name = "";
		String password = "";
		boolean flag = false;
		Date inputDate = null;
		
		Optional<LoginEntity> opt = lr.findById(le.getId());
		
		if(opt.isPresent()) {//아이디에 해당하는 회원이 있니?
			password = opt.get().getPassword();
			name= opt.get().getName();
			inputDate = opt.get().getInput_date();
			//비번을 비교
			PasswordEncoder pe = new BcryptPassword4jPasswordEncoder();
			flag = pe.matches(le.getPassword(), password); //입력된 비번과 DB에서 가지고 온 비번이 맞는가?
			
		}
		
		if(flag) {
			TextEncryptor te = Encryptors.text(key, salt);
			
			name = te.decrypt(name);
			
			lVO = new LoginVO(le.getId(), name, flag, inputDate);
		} 
		
		System.out.println(name + " / " + password);
		System.out.println(lVO);
		
		return lVO;
	}
}
