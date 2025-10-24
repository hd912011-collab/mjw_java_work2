package jdbcPro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Date;

public class MysqlEx01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/javadb";
		String user="pgm";
		String password="1234";
		
		String sql="select * from book";
		
		Connection con=null;
		Statement stmt=null;
		ResultSet rs=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("드라이브 로드 성공");
			
			con=DriverManager.getConnection(url,user,password);
			System.out.println("db연결 성공");
			
			stmt=con.createStatement();
			rs=stmt.executeQuery(sql);
			
			while(rs.next()) {
				int bid=rs.getInt("bid");
				String title=rs.getString("title");
				String author=rs.getString("author");
				String pub=rs.getString("pub");
				int price=rs.getInt("price");
				Date pubdate=rs.getDate("pubdate");
				Timestamp pubdate2=rs.getTimestamp("pubdate");
				System.out.println(bid+" "+title+" "+author+" "+pub+" "+price+" "+pubdate);
				System.out.println(pubdate2);
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}

	}

}
