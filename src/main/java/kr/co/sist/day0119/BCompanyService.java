package kr.co.sist.day0119;

import java.util.List;

public class BCompanyService implements Service {
	private DAO dao;
	
	/**
	 * 생성자 의존성 주입(업무를 처리하려면 DB가 필요해요!!!)
	 * @param dao
	 */
	public BCompanyService(DAO dao) {
		this.dao = dao;
	}//BCompanyService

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
