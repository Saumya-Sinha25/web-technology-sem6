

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
 * Servlet implementation class RetrieveDoctor
 */
@WebServlet("/RetrieveDoctor")
public class RetrieveDoctor extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RetrieveDoctor() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//		String did = request.getParameter("did");
			PrintWriter out = response.getWriter();
			try {
				
			Connection c = GetConnection.getConnection();
			String sql = "select * from doctor";
			
			PreparedStatement ps = c.prepareStatement(sql);
			ps.addBatch();
			
			ResultSet r = ps.executeQuery();
			ResultSetMetaData rms = r.getMetaData();
			ps.clearBatch();
			
			out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body class=\"sub-page\">");
			out.println("<h2>Doctors Directory</h2>");
			out.println("<p style=\"color: var(--text-secondary); margin-bottom: 2rem;\">Overview of registered physicians and specialists.</p>");
			out.println("<table class=\"modern-table\">");
			out.println("<thead><tr>");
			out.println("<th>ID</th>");
			out.println("<th>Name</th>");
			out.println("<th>Email</th>");
			out.println("<th>Phone</th>");
			out.println("<th>Age</th>");
			out.println("<th>Join Date</th>");
			out.println("<th>Salary</th>");
			out.println("<th>Specialty</th>");
			out.println("<th>Patient IDs</th>");
			out.println("<th>Action</th>");
			out.println("</tr></thead><tbody>");
			while(r.next()){
				out.println("<tr>");
				out.println("<td>" + r.getString("did") + "</td>");
				out.println("<td>" + r.getString("name") + "</td>");
				out.println("<td>" + r.getString("email") + "</td>");
				out.println("<td>" + r.getString("phone") + "</td>");
				out.println("<td>" + r.getString("age") + "</td>");
				out.println("<td>" + r.getString("joindate") + "</td>");
				out.println("<td>$" + String.format("%,d", r.getLong("salary")) + "</td>");
				out.println("<td>" + r.getString("specialist") + "</td>");
				out.println("<td>" + (r.getString("patients").equals("-1") ? "None" : r.getString("patients")) + "</td>");
				out.println("<td>" + "<form method=\"GET\" action=\"RetrievePatientsDID\"><input hidden value =\"" + r.getString("did") + "\" name=\"did\"><button type=\"submit\" class=\"btn btn-secondary\" style=\"padding: 0.4rem 0.8rem !important; font-size: 0.85rem !important; width: auto !important;\">Patients</button></form></td>");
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
