package kr.co.sist.member.login;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;

import kr.co.sist.member.MemberDomain;

@Service
public class LoginService {
	@Autowired(required = false)
	private LoginDAO lDAO;
	
	@Value("${user.crypto.key}")
	private String key;
	@Value("${user.crypto.salt}")
	private String salt;
	
	public void insertMemberHistory(LoginDTO lDTO) {
		try {
			lDAO.insertLoginHistory(lDTO);
		} catch (PersistenceException pe) {
			pe.printStackTrace();
		}
	}//insertMemberHistory
	
	public MemberDomain searchOneMember(LoginDTO lDTO){
		MemberDomain md = null;
		
		try {
			md = lDAO.selectOneMember(lDTO); //아이디를 넣어서 이름, 이메일, 비밀번호 검색
			
			if(md == null) {
				md = new MemberDomain();
				md.setResultMsg("아이디가 존재하지 않습니다.");
			} else { //아이디는 존재함
				//비밀번호가 검색: BcryptPasswordEncoder 사용 -> 비교
				BCryptPasswordEncoder bce = new BCryptPasswordEncoder();
				
				if(bce.matches(lDTO.getPassword(), md.getPassword())) {
					//비밀번호가 일치하는 경우
					md.setResultMsg("로그인 성공");
					lDTO.setResult("S");
					//복호화
					String email = md.getEmail();
					
					TextEncryptor te = Encryptors.text(key, salt);
					
					md.setName(te.decrypt(md.getName()));
					
					if(email != null && !"".equals(email)) {
						md.setEmail(te.decrypt(email));
					}//end if
				} else {
					//비밀번호가 불일치하는 경우
					md.setResultMsg("로그인 실패");
					lDTO.setResult("F");
					
				}
				
				insertMemberHistory(lDTO);
			}//end if
			
		} catch (PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return md;
	}
}
