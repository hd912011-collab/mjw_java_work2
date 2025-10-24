package ex01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

public class OjdbcEx01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		Statement stmt=null;
		ResultSet rs=null;
		String sql="select * from book";
		String url="jdbc:oracle:thin:@localhost:1521:xe";
		String user="scott";
		String password="tiger";
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("드라이브로드 성공");
			
			con=DriverManager.getConnection(url,user,password);
			stmt=con.createStatement();
			rs=stmt.executeQuery(sql);
			
			while(rs.next()) {
				int bno=rs.getInt("bno");
				String title=rs.getString("title");
				String author=rs.getString("author");
				String pub=rs.getString("pub");
				int price=rs.getInt("price");
				Timestamp pubdate=rs.getTimestamp("pubdate");
				System.out.println(bno+" "+title+" "+author+" "+pub+" "+price+" "+pubdate);
				
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
