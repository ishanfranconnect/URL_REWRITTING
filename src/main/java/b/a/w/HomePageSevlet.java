package b.a.w;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomePageSevlet extends HttpServlet{
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter po=resp.getWriter();
		String n=req.getParameter("textinputbox");
		po.println(n+"you are on home page");
		po.println("<a href='product?savedName="+n+"'>Go to product page!!</a>");
	}
	
}
