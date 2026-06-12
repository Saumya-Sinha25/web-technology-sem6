

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Discharge
 */
@WebServlet("/Discharge")
public class Discharge extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Discharge() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		
		double total = 0;
		Connection c = GetConnection.getConnection();
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String pid = request.getParameter("pid");
		int days = Integer.valueOf(request.getParameter("days"));
		int daycost = Integer.valueOf(request.getParameter("daycost"));
		String medData = request.getParameter("mc");
		String[] mcs = medData.split(";");

		out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body class=\"sub-page\">");
		
		try {
			String patientName = "Unknown Patient";
			String doctorName = "Unknown Doctor";
			
			java.sql.PreparedStatement psPat = c.prepareStatement("SELECT name, doctor FROM patient WHERE pid = ?");
			psPat.setInt(1, Integer.valueOf(pid));
			ResultSet rsPat = psPat.executeQuery();
			if (rsPat.next()) {
				patientName = rsPat.getString("name");
				String doctorId = rsPat.getString("doctor");
				
				java.sql.PreparedStatement psDoc = c.prepareStatement("SELECT name FROM doctor WHERE did = ?");
				psDoc.setInt(1, Integer.valueOf(doctorId));
				ResultSet rsDoc = psDoc.executeQuery();
				if (rsDoc.next()) {
					doctorName = rsDoc.getString("name");
				}
				rsDoc.close();
				psDoc.close();
			}
			rsPat.close();
			psPat.close();

			double medicineCosts = 0;
			StringBuilder medSummary = new StringBuilder();
			for(String mc : mcs){
				if(mc.trim().isEmpty()) continue;
				String[] parts = mc.split(",");
				if (parts.length < 2) continue;
				String mid = parts[0];
				int count = Integer.valueOf(parts[1]);
				
				java.sql.PreparedStatement psMed = c.prepareStatement("SELECT name, price FROM medicine WHERE mid = ?");
				psMed.setInt(1, Integer.valueOf(mid));
				ResultSet rsMed = psMed.executeQuery();
				if (rsMed.next()) {
					String medName = rsMed.getString("name");
					double price = Double.valueOf(rsMed.getString("price"));
					double itemTotal = price * count;
					medicineCosts += itemTotal;
					medSummary.append(medName).append(" (x").append(count).append("): $").append(String.format("%.2f", itemTotal)).append("<br>");
				}
				rsMed.close();
				psMed.close();
			}
			
			double roomCosts = days * daycost;
			total = roomCosts + medicineCosts;
			
			java.sql.PreparedStatement psBill = c.prepareStatement(
				"INSERT INTO billing(pid, patient_name, doctor_name, days_admitted, day_cost, medicine_costs, total_amount, discharge_date) VALUES(?, ?, ?, ?, ?, ?, ?, ?)"
			);
			psBill.setInt(1, Integer.valueOf(pid));
			psBill.setString(2, patientName);
			psBill.setString(3, doctorName);
			psBill.setInt(4, days);
			psBill.setDouble(5, daycost);
			psBill.setDouble(6, medicineCosts);
			psBill.setDouble(7, total);
			psBill.setString(8, new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
			psBill.executeUpdate();
			psBill.close();

			java.sql.PreparedStatement psDel = c.prepareStatement("DELETE FROM patient WHERE pid = ?");
			psDel.setInt(1, Integer.valueOf(pid));
			psDel.executeUpdate();
			psDel.close();
			
			out.println("<div class=\"invoice-card\">");
			out.println("<div class=\"invoice-header\">");
			out.println("<h2>DISCHARGE INVOICE</h2>");
			out.println("<p class=\"invoice-subtitle\">Hospital Billing System</p>");
			out.println("</div>");
			out.println("<div class=\"invoice-details\">");
			out.println("<p><strong>Patient Name:</strong> " + patientName + " (ID: #" + pid + ")</p>");
			out.println("<p><strong>Doctor In Charge:</strong> " + doctorName + "</p>");
			out.println("<p><strong>Discharge Date:</strong> " + new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()) + "</p>");
			out.println("</div>");
			out.println("<hr class=\"invoice-divider\">");
			out.println("<div class=\"invoice-charges\">");
			out.println("<div class=\"charge-item\"><span class=\"charge-label\">Room Charges (" + days + " days @ $" + daycost + "/day):</span> <span class=\"charge-val\">$" + String.format("%.2f", roomCosts) + "</span></div>");
			if (medicineCosts > 0) {
				out.println("<div class=\"charge-item\"><span class=\"charge-label\">Medicine Charges:</span> <span class=\"charge-val\">$" + String.format("%.2f", medicineCosts) + "</span></div>");
				out.println("<p class=\"med-breakdown\">" + medSummary.toString() + "</p>");
			}
			out.println("</div>");
			out.println("<hr class=\"invoice-divider\">");
			out.println("<div class=\"invoice-total\">");
			out.println("<span class=\"total-label\">TOTAL DUE:</span>");
			out.println("<span class=\"total-val\">$" + String.format("%.2f", total) + "</span>");
			out.println("</div>");
			out.println("<br><button class=\"btn btn-primary no-print\" onclick=\"window.print()\">Print Invoice</button>");
			out.println("</div>");
			
		} catch (Exception e) {
			out.println("<div class=\"invoice-card error-card\">");
			out.println("<h3>Discharge Failure</h3>");
			out.println("<p>An error occurred processing the billing invoice.</p>");
			out.println("<pre>" + e.toString() + "</pre>");
			out.println("<br><button class=\"btn btn-primary\" onclick=\"window.history.back()\">Go Back</button>");
			out.println("</div>");
			e.printStackTrace();
		}
		
		out.println("</body></html>");
	}

}
