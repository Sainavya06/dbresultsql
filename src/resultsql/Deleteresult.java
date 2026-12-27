package resultsql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Deleteresult {
	public static void main(String[] args) {
		String sql="DELETE FROM results WHERE rollnumber = ?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1,23);
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("result deleted successfully");
			}else {
				System.out.println("result not found");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

