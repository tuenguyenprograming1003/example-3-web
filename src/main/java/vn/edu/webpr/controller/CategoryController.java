package vn.edu.webpr.controller;

import vn.edu.webpr.model.Category;
import vn.edu.webpr.model.User;
import vn.edu.webpr.service.CategoryService;
import vn.edu.webpr.service.impl.CategoryServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/category")
public class CategoryController extends jakarta.servlet.http.HttpServlet {
    private final CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action") == null ? "list" : req.getParameter("action");
        HttpSession session = req.getSession(false);
        User u = (User) (session != null ? session.getAttribute("account") : null);
        if (u == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        switch (action) {
            case "new":
                req.getRequestDispatcher("/views/category-form.jsp").forward(req, resp);
                break;
            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Category c = categoryService.findById(id);
                if (c == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
                if (c.getOwner() == null || c.getOwner().getId() != u.getId()) { resp.sendError(HttpServletResponse.SC_FORBIDDEN); return; }
                req.setAttribute("category", c);
                req.getRequestDispatcher("/views/category-form.jsp").forward(req, resp);
                break;
            case "delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                Category d = categoryService.findById(delId);
                if (d == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
                if (d.getOwner() == null || d.getOwner().getId() != u.getId()) { resp.sendError(HttpServletResponse.SC_FORBIDDEN); return; }
                categoryService.delete(delId);
                resp.sendRedirect(req.getContextPath() + getHomePathForRole(u.getRoleid()));
                break;
            case "view":
                int vid = Integer.parseInt(req.getParameter("id"));
                Category vc = categoryService.findById(vid);
                if (vc == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
                req.setAttribute("category", vc);
                req.getRequestDispatcher("/views/category-view.jsp").forward(req, resp);
                break;
            default:
                List<Category> list;
                if (u.getRoleid() == 2) {
                    list = categoryService.findByUserId(u.getId());
                } else {
                    list = categoryService.findAll();
                }
                req.setAttribute("categories", list);
                req.getRequestDispatcher(getHomeJspForRole(u.getRoleid())).forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idStr = req.getParameter("cateId");
        String name = req.getParameter("cateName");
        String icons = req.getParameter("icons");

        HttpSession session = req.getSession(false);
        User u = (User) (session != null ? session.getAttribute("account") : null);
        if (u == null) { resp.sendRedirect(req.getContextPath() + "/login"); return; }

        Category c = new Category();
        if (idStr != null && !idStr.isEmpty()) {
            c.setCateId(Integer.parseInt(idStr));
        }
        c.setCateName(name);
        c.setIcons(icons);
        // set owner as a lightweight user object with id only
        User owner = new User(); owner.setId(u.getId());
        c.setOwner(owner);

        // ensure only owner can update existing
        if (c.getCateId() != 0) {
            Category existing = categoryService.findById(c.getCateId());
            if (existing == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
            if (existing.getOwner() == null || existing.getOwner().getId() != u.getId()) { resp.sendError(HttpServletResponse.SC_FORBIDDEN); return; }
        }

        categoryService.save(c);
        resp.sendRedirect(req.getContextPath() + getHomePathForRole(u.getRoleid()));
    }

    private String getHomePathForRole(int role) {
        switch (role) {
            case 1: return "/user/home";
            case 2: return "/manager/home";
            case 3: return "/admin/home";
            default: return "/";
        }
    }

    private String getHomeJspForRole(int role) {
        switch (role) {
            case 1: return "/views/user/home.jsp";
            case 2: return "/views/manager/home.jsp";
            case 3: return "/views/admin/home.jsp";
            default: return "/views/waiting.jsp";
        }
    }
}

