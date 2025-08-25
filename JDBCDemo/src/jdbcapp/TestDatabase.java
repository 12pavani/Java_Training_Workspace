package jdbcapp;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleDriver;

public class TestDatabase {

	public static void main(String[] args) throws SQLException {
		DriverManager.registerDriver(new OracleDriver());
		String url = "jdbc:oracle:thin:@10.33.60.46:1521:xe";
		Connection conn = DriverManager.getConnection(url, "pavani","pavani");
		System.out.println("connected");
		String qry = "insert into customer values(?, ?)";
		PreparedStatement pst = conn.prepareStatement(qry);
		pst.setInt(1, 01);
		pst.setString(2, "pavani");
		int rows = pst.executeUpdate();
		System.out.println("inserted "+rows);
		conn.close();
	}

}
