package kr.co.sist.transaction;

import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionService {
	@Autowired(required = false)
	private TransactionMapper tm;
	
	@Transactional //서비스 메소드 안에 모든 서비스가 성공하면 commit, 하나라도 실패하면 rollback
	public boolean addTransaction(TransactionDTO tDTO) throws UncategorizedSQLException {
		boolean flag = false;
		
//		try {
			int cnt = tm.insertTransaction(tDTO);
			int cnt2 = tm.insertTransaction2(tDTO);
			
			System.out.println(cnt + " / " + cnt2);
			
			flag = (cnt + cnt2) == 2;
//		} catch(PersistenceException pe) {
//			pe.printStackTrace();
//		}
		
		
		return flag;
	}
}
