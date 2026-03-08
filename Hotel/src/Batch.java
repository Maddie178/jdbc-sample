import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Batch {
	public static void vehs() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/Hotel";
		String username = "root";
		String password = "madhan178";
		String query = "insert into entry values ( ? , ? , ? , ? , ?)";
		Connection con = DriverManager.getConnection(url, username, password);
		con.setAutoCommit(false);
		PreparedStatement ps = con.prepareStatement(query);
	    ps.setInt(1, 106);
	    ps.setString(2, "sabi");
	    ps.setString(3, "aadhar");
	    ps.setInt(4, 2);
	    ps.setString(5, "2026-04-17");
	    ps.addBatch();
	    ps.setInt(1, 107);
	    ps.setString(2, "habi");
	    ps.setString(3, "aadhar");
	    ps.setInt(4, 2);
	    ps.setString(5, "2026-04-17");
	    ps.addBatch();
	   
	   ps.executeBatch();
	    con.commit();
	    System.out.println("success");
	    con.close();
	}
public static void main(String[] args) throws Exception {
	vehs();
}
}
