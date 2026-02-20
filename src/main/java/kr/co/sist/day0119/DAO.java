package kr.co.sist.day0119;

import java.util.List;

/**
 * 구현해야할 DB 업무 목록 정의
 */
public interface DAO {
	public int insertMember(MemberDTO mDTO);
	public List<MemberDTO> selectAllMember();
}
