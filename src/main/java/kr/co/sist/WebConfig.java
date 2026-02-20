package kr.co.sist;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import kr.co.sist.interceptor.MyInterceptor;
import kr.co.sist.interceptor.MyInterceptor2;
import kr.co.sist.interceptor.SessionInterceptor;

/**
 * WebMvcConfigurer : 정적 리소스 매핑, 인터셉터 등록
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
	@Autowired
	private MyInterceptor myInterceptor;
	@Autowired
	private MyInterceptor2 myInterceptor2;
	@Autowired
	private SessionInterceptor sessionInterceptor;
	
	@Value("${user.addPath}")
	private List<String> addPath;
	@Value("${user.excludePath}")
	private List<String> excludePath;
	
	@Value("${user.upload-dir}")
	private String uploadDir;
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		/*
		 * System.out.println(addPath.size()); System.out.println(excludePath.size());
		 * 
		 * registry.addInterceptor(myInterceptor)//동작할 인터셉터 등록
		 * .addPathPatterns(addPath)//인터셉터가 동작할 경로
		 * .excludePathPatterns(excludePath)//인터셉터가 동작하지 않을 경로 ;
		 * 
		 * registry.addInterceptor(myInterceptor2)//동작할 인터셉터 등록
		 * .addPathPatterns(addPath)//인터셉터가 동작할 경로
		 * .excludePathPatterns(excludePath)//인터셉터가 동작하지 않을 경로 ;
		 */
		
		registry.addInterceptor(sessionInterceptor)
		.addPathPatterns(addPath)
		.excludePathPatterns(excludePath)
		;
	}
	
	/**
	 * HDD의 경로를 web browser에서 인식할 수 있도록 정적 리소스 매핑
	 */
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/upload/**")
		.addResourceLocations("file:///"+uploadDir);
	}
	
}
