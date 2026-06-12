

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RetrieveMedicine
 */
@WebServlet("/RetrieveMedicine")
public class RetrieveMedicine extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RetrieveMedicine() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		PrintWriter out = response.getWriter();
		try {
			
		Connection c = GetConnection.getConnection();
		String sql = "select * from medicine";
		
		PreparedStatement ps = c.prepareStatement(sql);
		ps.addBatch();
		
		ResultSet r = ps.executeQuery();
		ResultSetMetaData rms = r.getMetaData();
		ps.clearBatch();
		
		out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body class=\"sub-page\">");
		out.println("<h2>Medicine Store</h2>");
		out.println("<p style=\"color: var(--text-secondary); margin-bottom: 2rem;\">Overview of available pharmacy inventory and stock counts.</p>");
		out.println("<table class=\"modern-table\">");
		out.println("<thead><tr>");
		out.println("<th>Medicine ID</th>");
		out.println("<th>Name</th>");
		out.println("<th>Price ($)</th>");
		out.println("<th>Quantity in Stock</th>");
		out.println("</tr></thead><tbody>");
		while(r.next()){
			out.println("<tr>");
			out.println("<td>#" + r.getString("mid") + "</td>");
			out.println("<td>" + r.getString("name") + "</td>");
			out.println("<td>$" + String.format("%.2f", Double.valueOf(r.getString("price"))) + "</td>");
			out.println("<td>" + r.getString("count") + " units</td>");
			out.println("</tr>");
		}
		out.println("</tbody></table></body></html>");
	} catch (SQLException e) { 
		response.setContentType("text/html");  
		out.println("<br><br><br><h1 align=center><font color=\"red\">TRY AGAIN<br></font></h1>");  
		e.printStackTrace();
	}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		
		
		
	}

}
