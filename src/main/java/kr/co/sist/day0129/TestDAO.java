package kr.co.sist.day0129;

import java.sql.SQLException;
import java.util.Random;

import org.springframework.stereotype.Repository;

@Repository
public class TestDAO {
	public void insert() throws SQLException {
		System.out.println("insert method 실행됨");
	}
	
	public String select() throws SQLException {
		System.out.println("select method 실행됨");
		
		return "오늘은 목요일 입니다";
	}
	
	public TestDomain selectTest() throws SQLException {
		TestDomain td = new TestDomain("민병조", 25);
		
		return td;
	}
	
	public TestDomain selectTest2() throws SQLException {
		TestDomain td = new TestDomain("민병조", 25);
		
		System.out.println("검색----------");
		
		try {
			Thread.sleep(new Random().nextInt(30));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		return td;
	}
	
	public TestDomain selectTest3() throws SQLException {
		TestDomain td = new TestDomain("민병조", 25);
		
		if(new Random().nextBoolean()) {
			throw new SQLException("SQL 예외가 발생했습니다");
		}
		
		return td;
	}
	
	public void insert(String name, int age) throws SQLException {
		System.out.println("insert method 실행됨: " + name + " / " + age);
	}
	
	public void insert(TestDTO tDTO) throws SQLException {
		System.out.println("DTO를 사용한 insert method 실행됨: " + tDTO.getName() + " / " + tDTO.getAge());
	}
}
