package kr.co.sist.useDI;

import java.io.UnsupportedEncodingException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

@org.springframework.stereotype.Service("serviceA")
public class ACompanyService implements Service {
	@Value("${user.upload-dir}")
	private String uploadDir;
	@Value("${prog.version}")
	private String version;
	@Value("${prog.date}")
	private String date;
	@Value("${prog.dev}")
	private String devName;
	
	@Qualifier("oracleDAO")
	@Autowired(required = false)
	private DAO dao;
	
	@Override
	public boolean addMember(MemberDTO mDTO) {
		System.out.println(uploadDir);
		System.out.println(version);
		System.out.println(date);
		
		try {
			System.out.println(new String(devName.getBytes("8859_1"), "UTF-8"));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		
		
		int cnt = dao.insertMember(mDTO);
		
		return cnt==1;
	}

	@Override
	public List<MemberDTO> searchAllMember() {
		return dao.selectAllMember();
	}

}
