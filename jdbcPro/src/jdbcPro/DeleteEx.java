package jdbcPro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		String url="jdbc:mysql://localhost:3306/javadb";
		String user="pgm";
		String password="1234";
		
		String sql="delete from book where bid=?";
		System.out.println("책번호 입력");
		int bid=sc.nextInt();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			ps=con.prepareStatement(sql);
			ps.setInt(1, bid);
			int n=ps.executeUpdate();
			System.out.println(n+"개 데이터 삭제");
			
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
