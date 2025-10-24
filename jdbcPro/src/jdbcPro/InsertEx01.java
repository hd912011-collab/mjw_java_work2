package jdbcPro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertEx01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		Connection con=null;
		Statement stmt=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		
		String url="jdbc:mysql://localhost:3306/javadb";
		String user="pgm";
		String password="1234";
		System.out.println("제목, 저자, 출판사, 가격 입력");
		//sc.nextLine();
		String title=sc.next();
		String author=sc.next();
		String pub=sc.next();
		int price=sc.nextInt();
		System.out.println("자료입력 끝");
		
		String sql="insert into book(title, author,pub,price) "
				+ "values('"+title+"','"+author+"','"+pub+"',"+price+")";
		String sql1="insert into book(title, author,pub,price)"
				+ " values('자바프로그래밍','김자바','자바출판사',500)";
		String sql2="insert into book(title, author, pub, price) values(?,?,?,?)";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,user,password);
			//stmt=con.createStatement();
			//int n=stmt.executeUpdate(sql);
			ps=con.prepareStatement(sql2);
			ps.setString(1, title);
			ps.setString(2, author);
			ps.setString(3, pub);
			ps.setInt(4, price);
			int n=ps.executeUpdate();
			System.out.println("저장된 데이터수:"+n);

		}catch(ClassNotFoundException ex) {
			ex.printStackTrace();
		}catch(SQLException ex) {
			
		}finally {
			try {
				if(rs!=null) rs.close();
				if(stmt!=null)stmt.close();
				if(con!=null) con.close();
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
