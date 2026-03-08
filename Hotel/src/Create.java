import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Create {
	 public static void create() throws Exception {
	    	String url = "jdbc:mysql://127.0.0.1:3306/Hotel";
	    	String username ="root";
	    	String password ="madhan178";
	    	String query ="insert into entry value (?,?,?,?,?) ";
	    	Connection con =DriverManager.getConnection(url, username, password);
	    	PreparedStatement ps = con.prepareStatement(query);
	    	ps.setInt(1,104);
	    	ps.setString(2,"mr alla");
	    	ps.setString(3, "licence" );
	    	ps.setInt(4, 3);
	    	ps.setString(5, "2026-08-11");
	    	ps.executeUpdate();
	    	con.close();
	    	
	    }

		public static void main(String[] args) throws Exception{
			create();
		}
}
