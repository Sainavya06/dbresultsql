package resultsql;
import java.sql.Connection;
import java.sql.SQLException;
public class TestConnection {
	public static void main(String[] args) {
		try (Connection con = DBConnection.getConnection()) {
			if (con != null) {
				System.out.println("JDBC Connection Successful");
			} else {
				System.out.println("Connection failed");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}