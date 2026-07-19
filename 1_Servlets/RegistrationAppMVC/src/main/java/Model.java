import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Model {
	
	
	    private String uname;
	    private String upassword;
	    private String email;
	    private String ucity;
	    
	    int rowAffected;
	    private Connection connect = null;
	    private PreparedStatement stmnt = null;
	    
		public String getUname() {
			return uname;
		}
		public void setUname(String uname) {
			this.uname = uname;
		}
		public String getUpassword() {
			return upassword;
		}
		public void setUpassword(String upassword) {
			this.upassword = upassword;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getUcity() {
			return ucity;
		}
		public void setUcity(String ucity) {
			this.ucity = ucity;
		}
	    
		/// now writing the main logic to save the data into the DB
		
		public int register() {
			
			try {
				connect = jdbcUtil.getConnection();
				
				String sql = "INSERT INTO Servlet_personalinfo(uname, email, upassword, ucity) VALUES (?, ?, ?, ?)";
				stmnt = connect.prepareStatement(sql);
				
				/// setting the recieved values
				stmnt.setString(1, uname);
				stmnt.setString(2, email);
				stmnt.setString(3, upassword);
				stmnt.setString(4, ucity);
				
			    rowAffected = stmnt.executeUpdate();
			} 
			catch (SQLException e) {
				e.printStackTrace();
			}
			
			finally {
				
				try {
					jdbcUtil.closeConnection(connect, stmnt);
				} 
				catch (SQLException e) {
					e.printStackTrace();
				}
			}
			
			return rowAffected;
			
		}

}
