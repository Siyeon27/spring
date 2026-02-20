package kr.co.sist.useDI;

import java.util.List;

public interface Service {
	public boolean addMember(MemberDTO mDTO);
	public List<MemberDTO> searchAllMember();
}
