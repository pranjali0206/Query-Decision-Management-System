// File: src/main/java/controllers/AdminDashboardServlet.java
package controllers;

import models.Category;
import models.CategoryDao;
import models.User;
import models.UserDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Servlet implementation for the Admin Dashboard.
 * It enforces UTF‑8 encoding and ADMIN-only access,
 * then queries total users and total categories
 * and forwards them to the JSP view.
 */
@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Must call setCharacterEncoding before any getParameter/use of request
        req.setCharacterEncoding("UTF-8");  // :contentReference[oaicite:1]{index=1}
        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Object userObj = session.getAttribute("user");
        if (!(userObj instanceof User)) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        User currentUser = (User) userObj;
        if (currentUser.getRole() == null
                || !"ADMIN".equals(currentUser.getRole().getRoleName())) {

            resp.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "You are not authorized to view this page.");
            return;
        }

        int totalCategories = 0;
        int totalUsers = 0;
        try {
            List<Category> cats = CategoryDao.listAll();
            totalCategories = (cats != null ? cats.size() : 0);

            List<User> users = UserDao.listAll();
            totalUsers = (users != null ? users.size() : 0);
        } catch (SQLException e) {
            log("Error fetching counts", e);
        }

        req.setAttribute("totalCategories", totalCategories);
        req.setAttribute("totalUsers", totalUsers);

        req.getRequestDispatcher("/WEB-INF/admin/admin-dashboard.jsp")
           .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
