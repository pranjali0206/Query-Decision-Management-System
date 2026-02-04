// controllers/CategoryFormServlet.java
package controllers;

import models.Category;
import models.CategoryDao;
import models.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Serves form for add/edit category and handles submissions.
 */
@WebServlet("/admin/category-form")
public class CategoryFormServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");  // must be first
        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null || !(session.getAttribute("user") instanceof User)
                || !"ADMIN".equals(((User) session.getAttribute("user")).getRole().getRoleName())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String id = req.getParameter("id");
        if (id != null && !id.isBlank()) {
            try {
                Category cat = CategoryDao.findById(Integer.parseInt(id));
                req.setAttribute("category", cat);
            } catch (SQLException e) {
                log("Error loading category for edit", e);
                req.setAttribute("errorMessage", "Unable to edit category.");
            }
        }

        req.getRequestDispatcher("/WEB-INF/admin/category-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String name = req.getParameter("name");
        String desc = req.getParameter("description");
        String id = req.getParameter("categoryId");

        Category c = new Category();
        c.setName(name);
        c.setDescription(desc);

        if (id != null && !id.isBlank()) {
            try {
                c.setCategoryId(Integer.parseInt(id));
            } catch (NumberFormatException ignored) { }
        }

        try {
            CategoryDao.save(c);
        } catch (SQLException e) {
            log("Failed to save category", e);
            req.setAttribute("errorMessage", "Error saving category.");
            req.setAttribute("category", c);
            req.getRequestDispatcher("/WEB-INF/admin/category-form.jsp").forward(req, resp);
            return;
        }

        resp.sendRedirect("categories");
    }
}
