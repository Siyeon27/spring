package kr.co.sist.day0119;

import java.util.List;

public class ACompanyService implements Service {
	private DAO dao;
	
	/**
	 * 생성자 의존성 주입(업무를 처리하려면 DB가 필요해요!!!)
	 * @param dao
	 */
	public ACompanyService(DAO dao) {
		this.dao = dao;
	}

	@Override
	public boolean addMember(MemberDTO mDTO) {
		int cnt = dao.insertMember(mDTO);
		
		return cnt==1;
	}

	@Override
	public List<MemberDTO> searchAllMember() {
		return dao.selectAllMember();
	}

}
