

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;

	public class Delete {
		
		public static void del() throws Exception{
			String url = "jdbc:mysql://127.0.0.1:3306/Hotel";
			String username = "root";
			String password = "madhan178";
			String query = "delete from entry where roomno = 101";
			
			Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement ps = con.prepareStatement(query);
			ps.executeUpdate();
			con.close();
		}

		public static void main(String[] args) throws Exception {
			del();

	}
	}


