package jdbcPro;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Scanner;

public class SelectOneEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Scanner sc=new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/javadb";
		String user="pgm";
		String password="1234";
		String sql="select * from book where bid=?";
		
		System.out.println("책제목 입력");
		int id=sc.nextInt();
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			ps=con.prepareStatement(sql);
			ps.setInt(1, id);
			
			rs=ps.executeQuery();
			if(rs.next()) {
				int bid=rs.getInt("bid");
				String title=rs.getString("title");
				String author=rs.getString("author");
				String pub=rs.getString("pub");
				int price=rs.getInt("price");
				Timestamp pubdate=rs.getTimestamp("pubdate");
				System.out.println(bid+" "+title+" "+author+" "+pub+" "+price+" "+pubdate);
			}
			
		}catch(ClassNotFoundException ex) {
			ex.printStackTrace();
		}catch(SQLException ex) {
			ex.printStackTrace();
		}finally {
			try {
				if(rs!=null)rs.close();
				if(ps!=null)ps.close();
				if(con!=null)con.close();
			}catch(Exception e) {}
		}
		

	}

}
