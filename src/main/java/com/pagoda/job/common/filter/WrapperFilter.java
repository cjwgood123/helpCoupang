package com.pagoda.job.common.filter;

import com.pagoda.job.common.support.CustomContentCachingRequestWrapper;
import com.pagoda.job.common.util.RequestUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * date           : 24. 7. 5.
 * description    : 리퀘스트 래퍼 필터
 */
@Component
public class WrapperFilter extends OncePerRequestFilter {
    private final List<String> excludePatterns;

    public WrapperFilter(List<String> excludePatterns) {
        this.excludePatterns = excludePatterns;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws ServletException, IOException {
        String uri = req.getRequestURI();
        boolean shouldExclude = excludePatterns.stream().anyMatch(pattern ->
            pattern.endsWith("/**") ? uri.startsWith(pattern.replace("/**", ""))
                : uri.matches(pattern.replace("**", ".*"))
        );

        if (shouldExclude || RequestUtils.isMultipartContent(req)) {
            chain.doFilter(req, res);
        } else {
            CustomContentCachingRequestWrapper wrappedReq = new CustomContentCachingRequestWrapper(req);
            chain.doFilter(wrappedReq, res);
        }
    }
}
