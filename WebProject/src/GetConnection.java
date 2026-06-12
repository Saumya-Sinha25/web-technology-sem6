import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {
	public static Connection c = null;
	private GetConnection()
	{
		
	}
	public static Connection getConnection(){
		try {
			if(c == null || c.isClosed()) {
				Class.forName("com.mysql.cj.jdbc.Driver");
				c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return c;
	}

}
