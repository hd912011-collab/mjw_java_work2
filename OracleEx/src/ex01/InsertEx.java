package ex01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
		
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		
		String url="jdbc:oracle:thin:@localhost:1521:xe";
		String user="scott";
		String password="tiger";
		System.out.println("번호, 제목, 저자, 출판사, 가격 입력");
		//sc.nextLine();
		int bno=sc.nextInt();
		String title=sc.next();
		String author=sc.next();
		String pub=sc.next();
		int price=sc.nextInt();
		System.out.println("자료입력 끝");
		
		String sql="insert into book(bno, title, author, pub, price) values(?,?,?,?,?)";
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			con=DriverManager.getConnection(url,user,password);
			
			//stmt=con.createStatement();
			//int n=stmt.executeUpdate(sql);
			ps=con.prepareStatement(sql);
			ps.setInt(1, bno);
			ps.setString(2, title);
			ps.setString(3, author);
			ps.setString(4, pub);
			ps.setInt(5, price);
			int n=ps.executeUpdate();
			System.out.println("저장된 데이터수:"+n);

		}catch(ClassNotFoundException ex) {
			ex.printStackTrace();
			
		}catch(SQLException ex) {
			ex.printStackTrace();
			
		}finally {
			try {
				if(rs!=null) rs.close();
				if(ps!=null) ps.close();
				if(con!=null) con.close();
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
