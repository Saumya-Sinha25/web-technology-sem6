import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RetrieveBills")
public class RetrieveBills extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		Connection c = GetConnection.getConnection();
		out.println("<html><head>");
		out.println("<link rel=\"stylesheet\" href=\"css/style.css\">");
		out.println("</head><body class=\"sub-page\">");
		out.println("<h2>Billing & Invoice History</h2>");
		out.println("<table class=\"modern-table\">");
		out.println("<thead><tr>");
		out.println("<th>Invoice ID</th>");
		out.println("<th>Patient Name</th>");
		out.println("<th>Doctor In Charge</th>");
		out.println("<th>Days Admitted</th>");
		out.println("<th>Room Rate ($)</th>");
		out.println("<th>Medicine Charges ($)</th>");
		out.println("<th>Total Billed ($)</th>");
		out.println("<th>Discharge Date</th>");
		out.println("</tr></thead><tbody>");

		if (c != null) {
			try {
				Statement s = c.createStatement();
				ResultSet rs = s.executeQuery("SELECT bill_id, patient_name, doctor_name, days_admitted, day_cost, medicine_costs, total_amount, discharge_date FROM billing ORDER BY bill_id DESC");
				while (rs.next()) {
					out.println("<tr>");
					out.println("<td>#" + rs.getInt("bill_id") + "</td>");
					out.println("<td>" + rs.getString("patient_name") + "</td>");
					out.println("<td>" + rs.getString("doctor_name") + "</td>");
					out.println("<td>" + rs.getInt("days_admitted") + "</td>");
					out.println("<td>$" + String.format("%.2f", rs.getDouble("day_cost")) + "</td>");
					out.println("<td>$" + String.format("%.2f", rs.getDouble("medicine_costs")) + "</td>");
					out.println("<td><strong>$" + String.format("%.2f", rs.getDouble("total_amount")) + "</strong></td>");
					out.println("<td>" + rs.getString("discharge_date") + "</td>");
					out.println("</tr>");
				}
				rs.close();
				s.close();
			} catch (Exception e) {
				e.printStackTrace();
				out.println("<tr><td colspan=\"8\">Error loading transactions: " + e.getMessage() + "</td></tr>");
			}
		} else {
			out.println("<tr><td colspan=\"8\">Database connection not available.</td></tr>");
		}
		out.println("</tbody></table>");
		out.println("</body></html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
