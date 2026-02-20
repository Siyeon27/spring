package kr.co.sist.day0119;

/**
 * 사용할 객체들의 생성 및 의존성 주입하는 일
 */
public class Assembly {
	public Service getBean(String selectCompany) {
		Service service = null;
		
		OracleDAOImpl oDAO = new OracleDAOImpl();//의존성 주입ㅂ할 객체
		MySqlDAOImpl mDAO = new MySqlDAOImpl();
		
		if("A".equals(selectCompany)) {
			service = new ACompanyService(oDAO);//의존성 받을 객체
		}//end if
		
		if("B".equals(selectCompany)) {
			service = new BCompanyService(mDAO);
		}
		
		return service;//의존성 주입 받은 객체가 반환
	}//getBean
}
