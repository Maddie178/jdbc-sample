import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;

public class Meta {
	
		public static void cfood() throws Exception{
			String url = "jdbc:mysql://127.0.0.1:3306/Hotel";
			String username = "root";
			String password = "madhan178";
			String query = "select * from entry";
			Connection con = DriverManager.getConnection(url, username, password);
			DatabaseMetaData dt = con.getMetaData();
			System.out.println("driver manager :" + dt.getDriverName());
			System.out.println("driver version " + dt.getDriverVersion());
			System.out.println("database name " + dt.getDatabaseProductName());
			System.out.println("database version: " + dt.getDatabaseProductVersion());
			System.out.println("colum name " + dt.getColumns(url, username, password, query));
		}
	public static void main(String[] args) throws Exception {
		cfood();
	}
	}
