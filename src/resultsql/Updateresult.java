package resultsql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Updateresult {

    public static void main(String[] args) {

        String sql = "UPDATE results SET name = ? WHERE rollnumber= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "hello");
            ps.setInt(2,22);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}