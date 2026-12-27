package resultsql;
	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	public class Displayresults {
	public static void main(String[] args) {
		String sql="SELECT * FROM RESULTS";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				System.out.println("ID: "+ rs.getInt("id"));
				System.out.println("Name: "+ rs.getString("name"));
				System.out.println("Rollnumber: "+ rs.getString("rollnumber"));
				System.out.println("Marks: "+ rs.getInt("marks"));
				System.out.println("______________");
			}
			}catch (SQLException e) {
				e.printStackTrace();
		}
	}
	}

