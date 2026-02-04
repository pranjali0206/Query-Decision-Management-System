// controllers/CategoryDeleteServlet.java
package controllers;

import models.CategoryDao;
import models.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Deletes a category by ID (admin only).
 */
@WebServlet("/admin/category-delete")
public class CategoryDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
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
                CategoryDao.delete(Integer.parseInt(id));
            } catch (SQLException e) {
                log("Error deleting category", e);
            }
        }
        resp.sendRedirect("categories");
    }
}
