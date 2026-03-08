import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Set {
		public static void get () throws Exception{
			String url = "jdbc:mysql://127.0.0.1:3306/Hotel";
			String username = "root";
			String password = "madhan178";
			String query = "select * from entry where roomno = 101";
			
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				System.out.println("Room no is "+ rs.getInt(1));
				System.out.println("Booking name is "+ rs.getString(2));
				System.out.println("ID proof is "+ rs.getString(3));
				System.out.println("No of members is "+ rs.getInt(4));
				System.out.println("Date of booking is "+ rs.getString(5));
			}
			con.close();
		}

		public static void main(String[] args) throws Exception {
			get();

	}

	}	           