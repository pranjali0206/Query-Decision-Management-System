// controllers/CategoryListServlet.java
package controllers;

import models.Category;
import models.CategoryDao;
import models.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Lists all categories for admin.
 */
@WebServlet("/admin/categories")
public class CategoryListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");  // must be before getParameter ([stackoverflow] turn0search32)
        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null || !(session.getAttribute("user") instanceof User)
                || !"ADMIN".equals(((User) session.getAttribute("user")).getRole().getRoleName())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            List<Category> categories = CategoryDao.listAll();
            req.setAttribute("categories", categories);
        } catch (SQLException e) {
            log("Unable to fetch categories", e);
            req.setAttribute("errorMessage", "Error fetching categories.");
        }

        req.getRequestDispatcher("/WEB-INF/admin/category-list.jsp").forward(req, resp);
    }
}
