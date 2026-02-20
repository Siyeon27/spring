package kr.co.sist.member;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import kr.co.sist.dao.MyBatisHandler;

@Repository
public class MemberDAO {
	public void insertMember(MemberDTO mDTO) throws PersistenceException {
		SqlSession ss = MyBatisHandler.getInstance().getMyBatisHandler(true);
		
		ss.insert("kr.co.sist.member.insertMember", mDTO);
		
		if(ss != null) { ss.close(); }//end if
	}//insertMember
	
	public List<MemberDomain> selectAllMember() throws PersistenceException {
		List<MemberDomain> list = null;
		
		SqlSession ss = MyBatisHandler.getInstance().getMyBatisHandler(true);
		
		list = ss.selectList("kr.co.sist.member.selectAllMember");
		
		if(ss != null) { ss.close(); }//end if
		
		return list;
	}
}//class
