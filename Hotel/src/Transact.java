import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Transact {
	public static void groots(){
		String url = "jdbc:mysql://127.0.0.1:3306/Hotel";
		String username = "root";
		String password = "madhan178";
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			con.setAutoCommit(false);
			Statement st = con.createStatement();
			st.executeUpdate("insert into entry values(105, 'Maddie' , 'pancard', 2,'2026-03-03' )");
			st.executeUpdate("update entry set bookingname = 'adhi' where roomno = 105");
			st.execute("delete from entry where roomno = 105");
			con.commit();
			System.out.println("Transcation success");
}catch(Exception e ){
	e.printStackTrace();
}
	}
public static void main(String[] args) {
	groots();
}
}
