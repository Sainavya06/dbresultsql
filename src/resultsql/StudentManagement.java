package resultsql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class StudentManagement {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter student name: ");
	String name=sc.nextLine();
	System.out.println("Enter rollnumber: ");
	String rollnumber=sc.nextLine();
	System.out.println("Enter marks: ");
	String marks=sc.nextLine();
	String sql = "INSERT INTO RESULTS"
			+"(name,rollnumber,marks)"
			+"VALUES(?,?,?)";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setString(1,name);
			ps.setString(2,rollnumber);
			ps.setString(3,marks);
			int result=ps.executeUpdate();
			if(result>0) {
				System.out.println("Results inserted successfully");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		sc.close();
}
}