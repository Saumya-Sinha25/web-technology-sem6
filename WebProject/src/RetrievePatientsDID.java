

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RetrievePatientsDID
 */
@WebServlet("/RetrievePatientsDID")
public class RetrievePatientsDID extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RetrievePatientsDID() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
		Connection c = GetConnection.getConnection();
		String did = request.getParameter("did");
		System.out.println(did);
		String sql = "select patients,name from doctor where did = "+did;
		try {
			Statement s = c.createStatement();
			ResultSet r = s.executeQuery(sql);
			r.next();
			String[] pList = r.getString("patients").split(",");
			String name = r.getString("name");
			ResultSet rrr = s.executeQuery("select * from patient");
			ResultSetMetaData rms = rrr.getMetaData();
			response.setContentType("text/html");  
			out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body class=\"sub-page\">");
			out.println("<h2>Patients Assigned to " + name + "</h2>");
			out.println("<p style=\"color: var(--text-secondary); margin-bottom: 2rem;\">Active patient list for doctor consultation.</p>");
			out.println("<table class=\"modern-table\">");
			out.println("<thead><tr>");
			out.println("<th>Patient ID</th>");
			out.println("<th>Name</th>");
			out.println("<th>Email</th>");
			out.println("<th>Phone</th>");
			out.println("<th>Age</th>");
			out.println("<th>Gender</th>");
			out.println("<th>Blood Group</th>");
			out.println("<th>Symptoms</th>");
			out.println("<th>Disease</th>");
			out.println("<th>Doctor ID</th>");
			out.println("<th>Admission Date</th>");
			out.println("</tr></thead><tbody>");
			for(String p: pList) {
				if(Integer.valueOf(p) >= 0){
					Statement ss = c.createStatement();
					ResultSet rr = ss.executeQuery("select * from patient where pid = "+p);
					if (rr.next()) {
						out.println("<tr>");
						out.println("<td>#" + rr.getString(1) + "</td>");
						out.println("<td>" + rr.getString(2) + "</td>");
						out.println("<td>" + rr.getString(3) + "</td>");
						out.println("<td>" + rr.getString(4) + "</td>");
						out.println("<td>" + rr.getString(5) + "</td>");
						out.println("<td>" + rr.getString(6) + "</td>");
						out.println("<td>" + rr.getString(7) + "</td>");
						out.println("<td>" + rr.getString(8) + "</td>");
						out.println("<td>" + rr.getString(9) + "</td>");
						out.println("<td>" + rr.getString(10) + "</td>");
						out.println("<td>" + rr.getString(11) + "</td>");
						out.println("</tr>");
					}
					rr.close();
					ss.close();
				}
			}
			out.println("</tbody></table></body></html>");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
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
