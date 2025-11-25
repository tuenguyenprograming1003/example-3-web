package vn.edu.webpr.controller;

import vn.edu.webpr.model.User;
import vn.edu.webpr.service.CategoryService;
import vn.edu.webpr.service.impl.CategoryServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(urlPatterns = {"/user/home","/manager/home","/admin/home"})
public class RoleHomeController extends jakarta.servlet.http.HttpServlet {
    private final CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        HttpSession session = req.getSession(false);
        User u = (User) (session != null ? session.getAttribute("account") : null);

        if (u == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        switch (path) {
            case "/user/home":
            case "/admin/home":
                req.setAttribute("categories", categoryService.findAll());
                break;
            case "/manager/home":
                req.setAttribute("categories", categoryService.findByUserId(u.getId()));
                break;
        }

        String jsp = "/views" + path + ".jsp";
        req.getRequestDispatcher(jsp).forward(req, resp);
    }
}

