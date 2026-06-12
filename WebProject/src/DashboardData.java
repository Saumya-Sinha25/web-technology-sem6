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

@WebServlet("/DashboardData")
public class DashboardData extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();

		int doctorsCount = 0;
		int patientsCount = 0;
		long medicinesCount = 0;
		double revenue = 0.0;

		Connection c = GetConnection.getConnection();
		if (c != null) {
			try {
				Statement s = c.createStatement();
				
				ResultSet rsDoc = s.executeQuery("SELECT COUNT(*) FROM doctor");
				if (rsDoc.next()) {
					doctorsCount = rsDoc.getInt(1);
				}
				rsDoc.close();

				ResultSet rsPat = s.executeQuery("SELECT COUNT(*) FROM patient");
				if (rsPat.next()) {
					patientsCount = rsPat.getInt(1);
				}
				rsPat.close();

				ResultSet rsMed = s.executeQuery("SELECT SUM(CAST(count AS SIGNED)) FROM medicine");
				if (rsMed.next()) {
					medicinesCount = rsMed.getLong(1);
				}
				rsMed.close();

				ResultSet rsRev = s.executeQuery("SELECT SUM(total_amount) FROM billing");
				if (rsRev.next()) {
					revenue = rsRev.getDouble(1);
				}
				rsRev.close();
				s.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		String json = String.format(
			"{\"doctorsCount\":%d,\"patientsCount\":%d,\"medicinesCount\":%d,\"revenue\":%.2f}",
			doctorsCount, patientsCount, medicinesCount, revenue
		);
		out.print(json);
		out.flush();
	}
}
