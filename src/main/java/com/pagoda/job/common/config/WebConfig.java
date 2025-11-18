package com.pagoda.job.common.config;

import com.pagoda.job.common.filter.WrapperFilter;
import com.pagoda.job.common.interceptor.LocaleInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * date           : 2024. 10. 15.
 * description    : 인터셉터 정의
 */
//@EnableWebMvc
@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final LocaleInterceptor localeInterceptor;


    private static final String[] STATIC_EXCLUDE_PATTERNS = new String[]{
            //인터셉터 , 필터에서 제외할 URL 패턴
            "/healthcheck.html",
            "/static/**",
            "/public/**",
            "/webjars/**",
            "/**/*.png",
            "/**/*.jpg",
            "/**/*.jpeg",
            "/**/*.gif",
            "/**/*.css",
            "/**/*.js",
            "/**/*.ico",
            "/**/*.svg",
            "/**/*.map",
            "/**/*.json",
            "/**/*.woff",
            "/**/*.woff2",
            "/**/*.ttf",
    };

    private static final String[] AUTH_EXCLUDE_PATTERNS = new String[]{
            "/adm/search/**",
            "/adm/auth/login",
            "/adm/auth/login-auto",
            "/adm/auth/logout",
            "/batch/**",
            "/error/**"
    };

    @Bean
    public MessageSource messageSource() {
        //다국어 지원을 위한 메시지 소스를 설정합니다. "messages/messages"라는
        //베이스 이름의 프로퍼티 파일을 사용하여 메시지를 관리합니다.
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("messages/messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setCacheSeconds(3600);
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }

    @Bean
    public LocaleResolver localeResolver(){
        SessionLocaleResolver localeResolver = new SessionLocaleResolver();
        localeResolver.setDefaultLocale(Locale.KOREAN); // 기본언어 설정
        return localeResolver;
    }

    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        LocaleChangeInterceptor localeChangeInterceptor = new LocaleChangeInterceptor();
        localeChangeInterceptor.setParamName("lang"); // 요청 파라미터 이름 설정
        return localeChangeInterceptor;
    }


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        //정적 리소스의 위치를 지정합니다. "/static/**" URL 패턴으로 접근하는
        // 리소스는 classpath:/static/ 또는 file:/webroot/static/에서 찾습니다.
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/", "file:/webroot/static/");

        // 업로드 파일 접근 허용 (환경별 경로)
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:/upload/");

        // 개발서버 절대 경로 접근 허용
        registry.addResourceHandler("/www/htdocs/NFS/b2b_npagoda/files/upload/**")
                .addResourceLocations("file:/www/htdocs/NFS/b2b_npagoda/files/upload/");

        // 로컬 환경용 경로 추가 (로컬에서도 이미지가 보이도록)
        registry.addResourceHandler("/www/htdocs/NFS/b2b_npagoda/files/upload/**")
                .addResourceLocations("file:C:/www/htdocs/NFS/b2b_npagoda/files/upload/");

        // spring내부에서만 캐싱조정해야할 경우 아래 설정(특정 리소스만 적용 등..)
        //.setCachePeriod(3600)   // 정적리소스를 3600초[1시간]동안 캐싱
        //.resourceChain(true);   // spring의 리소스체인 활성화(성능향상)
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(localeInterceptor)
                .order(1)
                .addPathPatterns("/**")
                .excludePathPatterns(STATIC_EXCLUDE_PATTERNS) // 제외할경로 추가
                .excludePathPatterns(AUTH_EXCLUDE_PATTERNS);  // 제외할경로 추가

    }

    // 루트 접속시 리다이렉트
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 루트 URL("/")에 접속하면 "/main/home"으로 리다이렉트합니다.
        registry.addRedirectViewController("/", "/main/home");
    }

    @Bean
    public FilterRegistrationBean<WrapperFilter> addFilter() {
        FilterRegistrationBean<WrapperFilter> registrationBean = new FilterRegistrationBean<>();
        List<String> excludePatterns = Arrays.asList(
                "/static/**", "/**/*.png", "/**/*.jpg", "/**/*.jpeg",
                "/**/*.gif", "/**/*.css", "/**/*.js", "/**/*.ico", "/**/*.svg"
        );
        registrationBean.setFilter(new WrapperFilter(excludePatterns));
        registrationBean.addUrlPatterns("/*");
        registrationBean.setOrder(0);
        return registrationBean;
    }
}
