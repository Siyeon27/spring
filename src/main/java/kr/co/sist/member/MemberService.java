package kr.co.sist.member;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;

@Service
public class MemberService {
	@Autowired(required = false)
	private MemberDAO mDAO;
	
	@Value("${user.crypto.key}")
	private String key;
	@Value("${user.crypto.salt}")
	private String salt;
	
	public boolean addMember(MemberDTO mDTO) {
		boolean flag = false;
		String email = mDTO.getEmail();
		
		//일방향 해시 : 비밀번호
		BCryptPasswordEncoder bpe = new BCryptPasswordEncoder(10);
		
		mDTO.setPassword(bpe.encode(mDTO.getPassword()));
		
		//암호화 : 이름, 이메일
		TextEncryptor te = Encryptors.text(key, salt);
		
		mDTO.setName(te.encrypt(mDTO.getName()));
		
		if(!email.isEmpty()) {
			mDTO.setEmail(te.encrypt(email));
		}//end if
		
		try {
			mDAO.insertMember(mDTO);
			flag = true;
		} catch (PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return flag;
	}//addMember
	
	public List<MemberDomain> searchAllMember(String role){
		List<MemberDomain> list = null;
		
		try {
			list = mDAO.selectAllMember();
			
			//암호화된 데이터를 복호화
			TextEncryptor te = Encryptors.text(key, salt);
			String email = null;
			String name = null;
			
			for(MemberDomain md : list) {
				md.setName(te.decrypt(md.getName()));
				email = md.getEmail();
				
				if(email != null) {
					md.setEmail(te.decrypt(md.getEmail()));
				}//end if
				
				if("G".equals(role)) {//일반 관리자: 제한된 정보 열람
					//이름의 가장 마지막 글자를 masking 처리
					name = md.getName();
					
					md.setName(name.substring(0, name.length() - 1) + "O");
				}//end if
			}//end for
		} catch (PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return list;
	}
}
