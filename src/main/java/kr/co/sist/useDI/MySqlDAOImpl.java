package kr.co.sist.useDI;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Repository;

@Repository("mysqlDAO")
public class MySqlDAOImpl implements DAO {

	@Override
	public int insertMember(MemberDTO mDTO) {
		int cnt = new Random().nextInt(2);
		
		System.out.println("MySql DBMS insert 수행 " + (cnt == 0 ? "실패" : "성공") + mDTO);
		
		return cnt;
	}

	@Override
	public List<MemberDTO> selectAllMember() {
		List<MemberDTO> list = new ArrayList<MemberDTO>();
		
		list.add(new MemberDTO(1, "탄지로"));
		list.add(new MemberDTO(2, "이치고"));
		list.add(new MemberDTO(3, "나루토"));
		list.add(new MemberDTO(4, "정대만"));
		
		return list;
	}

}
