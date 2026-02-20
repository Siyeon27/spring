package kr.co.sist.useDI;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

@org.springframework.stereotype.Service("serviceB")
public class BCompanyService implements Service {
	@Qualifier("mysqlDAO")
	@Autowired(required = false)
	private DAO dao;
	
	@Override
	public boolean addMember(MemberDTO mDTO) {
		int cnt = dao.insertMember(mDTO);
		
		return cnt==1;
	}//addMember

	@Override
	public List<MemberDTO> searchAllMember() {
		List<MemberDTO> list = dao.selectAllMember();
		
		for(MemberDTO mDTO : list) {
			mDTO.setName(mDTO.getName() + " 님");
		}//for
		
		return list;
	}//searchAllMember

}//class
