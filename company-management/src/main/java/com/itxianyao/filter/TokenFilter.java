package com.itxianyao.filter;

import com.itxianyao.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
@WebFilter(urlPatterns = "/*")
@Slf4j
public class TokenFilter implements Filter {

    private static final Map<Integer, Set<String>> JOB_PERMISSIONS = new HashMap<>();
    static {
        JOB_PERMISSIONS.put(1, Set.of("GET:/depts","GET:/emps","GET:/report/empJobData","GET:/report/empGenderData","POST:/upload"));
        JOB_PERMISSIONS.put(2, Set.of("GET:/depts","GET:/emps","GET:/report/empJobData","GET:/report/empGenderData","POST:/upload"));
        JOB_PERMISSIONS.put(3, Set.of("GET:/depts","GET:/emps","GET:/report/empJobData","GET:/report/empGenderData","POST:/upload"));
        JOB_PERMISSIONS.put(4, Set.of("GET:/depts","GET:/emps","GET:/report/empJobData","GET:/report/empGenderData","POST:/upload"));
        JOB_PERMISSIONS.put(5, Set.of("GET:/depts","GET:/emps","GET:/report/empJobData","GET:/report/empGenderData","POST:/upload"));
        JOB_PERMISSIONS.put(6, Set.of("GET:/depts","GET:/emps","GET:/report/empJobData","GET:/report/empGenderData","POST:/upload"));
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest servletRequest = (HttpServletRequest) request;
        HttpServletResponse servletResponse = (HttpServletResponse) response;

        log.info("拦截到请求...");
        String requestURI = servletRequest.getRequestURI();

        // 放行静态资源
        if (requestURI.endsWith(".html") || requestURI.endsWith(".js") || requestURI.endsWith(".css")
                || requestURI.endsWith(".png") || requestURI.endsWith(".jpg") || requestURI.endsWith(".ico")) {
            chain.doFilter(request, response);
            return;
        }

        if (requestURI.contains("/login")) {
            log.info("登录或注册请求，放行...");
            chain.doFilter(request, response);
            return;
        }

        String token = null;
        String authHeader = servletRequest.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        if (token == null || token.isEmpty()) {
            log.info("请求头中缺少token...，响应401");
            servletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try {
            Claims claims = JwtUtils.parseJWT(token);
            Integer job = (Integer) claims.get("job"); // 获取职位信息

            // 超级管理员放行
            if (job != null && job == 7) {
                chain.doFilter(request, response);
                return;
            }

            // 权限判断
            String method = servletRequest.getMethod(); // GET/POST/PUT/DELETE
            String permissionKey = method + ":" + requestURI; // 例如 GET:/depts
            Set<String> allowed = JOB_PERMISSIONS.get(job);

            if (allowed != null && allowed.contains(permissionKey)) {
                chain.doFilter(request, response);
                return;
            } else {
                log.info("职位无权限访问该接口，响应403");
                servletResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return;
            }

        } catch (Exception e) {
            log.info("token无效，响应401");
            servletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
    }
}