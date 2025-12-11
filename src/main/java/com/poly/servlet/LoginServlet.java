package com.poly.servlet;

import com.poly.DAO.UserDAO;
import com.poly.enity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet({"/login", "/views/login"}) // Map cả 2 đường dẫn để tránh lỗi 404
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            req.getSession().removeAttribute("user"); // Xóa session khi logout
            resp.sendRedirect("index.jsp");
        } else {
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        String password = req.getParameter("password");

        // --- MOCK LOGIN (TEST KHÔNG CẦN DB) ---
        // Khi nào bạn kết nối DB ổn thì thay đoạn này bằng UserDAO
        if ("admin".equals(id) && "123".equals(password)) {
            // 1. Tạo user giả lập
            User user = new User();
            user.setId(id);
            user.setPassword(password);
            user.setFullname("Nguyễn Văn Admin"); // Tên sẽ hiện lên header
            user.setEmail("admin@fpt.edu.vn");
            user.setAdmin(true);

            // 2. Lưu vào SESSION (Yêu cầu Bài 1)
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            // 3. Chuyển hướng về trang chủ
            // Lưu ý: dùng sendRedirect để URL trên browser đổi về index.jsp
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        } else {
            // Đăng nhập thất bại
            req.setAttribute("message", "Sai tài khoản hoặc mật khẩu! (Thử: admin/123)");
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        }
    }
}