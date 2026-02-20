package kr.co.sist.day0119;

import java.util.List;

public interface Service {
	public boolean addMember(MemberDTO mDTO);
	public List<MemberDTO> searchAllMember();
}
