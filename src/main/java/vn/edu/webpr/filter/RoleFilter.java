package vn.edu.webpr.filter;

import vn.edu.webpr.model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/user/*","/manager/*","/admin/*"})
public class RoleFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);
        User u = null;
        if (session != null) u = (User) session.getAttribute("account");

        String path = req.getRequestURI().substring(req.getContextPath().length());

        if (u == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int role = u.getRoleid();
        if (path.startsWith("/user/") && role == 1) {
            chain.doFilter(request, response);
            return;
        }
        if (path.startsWith("/manager/") && role == 2) {
            chain.doFilter(request, response);
            return;
        }
        if (path.startsWith("/admin/") && role == 3) {
            chain.doFilter(request, response);
            return;
        }

        // unauthorized
        resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Bạn không có quyền truy cập");
    }
}

