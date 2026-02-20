package kr.co.sist.interceptor;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
//1. HandlerInterceptor 구현하는 클래스 작성
public class SessionInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		boolean flag = false;
		
		System.out.println("1. PreHandle");
		
		//1. 세션 얻기
		HttpSession session = request.getSession();
		Object obj = session.getAttribute("userId");
		flag = obj != null; //로그인 상태
		
		System.out.println("세션에서 얻어온 값: " + session.getAttribute("userId"));
		
		//obj != null => 세션에 값이 없는 경우, 로그인을 하지 않았거나, 로그인을 했는데 시간이 지나서 사라짐
		if(!flag) { //로그인 상태가 아님
			response.sendRedirect("http://localhost:8080/login/loginFrm");
		}
		
		return flag;//세션에 값이 있다면 진행
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable ModelAndView modelAndView) throws Exception {
		System.out.println("2. PostHandle");
		
		
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable Exception ex) throws Exception {
		System.out.println("3. AfterCompletion");
		
		
	}
	
}
