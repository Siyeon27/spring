package kr.co.sist.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import kr.co.sist.interceptor.AdminInterceptor;
import kr.co.sist.interceptor.UserInterceptor;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
	@Value("${user.addPath}")
	private List<String> addPath;
	@Value("${user.excludePath}")
	private List<String> excludePath;
	@Value("${admin.addPath}")
	private List<String> adminAddPath;
	@Value("${admin.excludePath}")
	private List<String> adminExcludePath;
	@Autowired
	private UserInterceptor userInterceptor;
	@Autowired
	private AdminInterceptor adminInterceptor;
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(userInterceptor)//인터셉터 등록
		.addPathPatterns(addPath)//인터셉터가 동작할 경로
		.excludePathPatterns(excludePath)//인터셉터가 동작하지 않을 경로
		;
		
		registry.addInterceptor(adminInterceptor)
		.addPathPatterns(adminAddPath)
		.excludePathPatterns(adminExcludePath)
		;
		
	}
	
	
}
