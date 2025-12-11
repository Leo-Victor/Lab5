package com.poly.filter;

import com.poly.enity.Log;
import com.poly.enity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Date;

@WebFilter(urlPatterns = "/*", dispatcherTypes = DispatcherType.REQUEST)
public class AppFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // 1. Thiết lập UTF-8 cho tất cả request
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 2. Ghi nhận thông tin truy cập (Bài 3)
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if(user != null) {
            // Chỉ ghi log nếu người dùng đã đăng nhập
            Log log = new Log();
            log.setUri(request.getRequestURI());
            log.setTime(new Date());
            log.setUsername(user.getId()); // Hoặc user.getFullname()

            // Gọi DAO để lưu
            // Lưu ý: Trong thực tế nên dùng LogDAO riêng
            // new LogDAO().create(log);
            System.out.println("Logged access: " + user.getId() + " at " + request.getRequestURI());
        }

        chain.doFilter(req, resp); // Cho phép đi tiếp
    }

    @Override
    public void init(FilterConfig filterConfig) {}
    @Override
    public void destroy() {}
}