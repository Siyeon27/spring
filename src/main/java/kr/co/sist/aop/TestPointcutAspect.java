package kr.co.sist.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TestPointcutAspect {
	@Before("execution(public String kr.co.sist.day0128.TestPointcutService.test())")
	public void before() {
		System.out.println("반환형 String이면서 매개변수가 없는 test method");
	}
	
	@Before("execution(public String kr.co.sist.day0128.TestPointcutService.test(String))")
	public void before2() {
		System.out.println("반환형 String이면서 매개변수가 String인 test method");
	}
	
	@Before("execution(String kr.co.sist.day0128.*.test(String))")
	public void before3(JoinPoint jp) {
		System.out.println(jp.getSignature() + "day0128 패키지에서 모든 클래스가 String이 반환형이면서 매개변수가 String인 test method");
	}
	
	@Before("execution(String kr.co.sist.day0128.*.sear*(String))")
	public void before4(JoinPoint jp) {
		System.out.println(jp.getSignature() + "day0128 패키지에서 모든 클래스가 String이 반환형이면서 매개변수가 String이고 search로 시작되는 모든 method");
	}
	
	@Before("execution(* kr.co.sist.day0128.*.*(..))")
	public void before5(JoinPoint jp) {
		System.out.println(jp.getSignature() + "day0128.모든 클래스의 모든 method");
	}
}
