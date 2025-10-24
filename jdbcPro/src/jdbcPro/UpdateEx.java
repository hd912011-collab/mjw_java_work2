package jdbcPro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UpdateEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Scanner sc=new Scanner(System.in);
		
		String url="jdbc:mysql://localhost:3306/javadb";
		String user="pgm";
		String password="1234";
		String sql="update book set title=?, author=?, price=? where bid=?";
		System.out.println("번호,제목,저자,가격을 입력하세요");
		int bid=sc.nextInt();
		String title=sc.next();
		String author=sc.next();
		int price=sc.nextInt();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			ps=con.prepareStatement(sql);
			ps.setString(1, title);
			ps.setString(2, author);
			ps.setInt(3,price);
			ps.setInt(4, bid);
			int n=ps.executeUpdate();
			System.out.println(n+"개 데이터 수정");
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			try {
				if(rs!=null) rs.close();
				if(ps!=null) ps.close();
				if(con!=null) con.close();
			}catch(Exception ex) {}
		}
	}
}







