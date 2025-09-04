package controllers;

import java.io.IOException;
import java.util.List;

import dao.CategoryDao;
import dao.impl.CategoryDaoImpl;
import entity.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({ "/admin/category" })

public class CategoryController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CategoryDao categoryDao = new CategoryDaoImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Category> list = categoryDao.findAll();
		req.setAttribute("listcate", list);
		req.getRequestDispatcher("/views/category-list.jsp").forward(req, resp);

	}
}
