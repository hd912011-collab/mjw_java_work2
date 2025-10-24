package exam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class JDBCPro {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	
	private JDBCPro() {
	}
	public static JDBCPro getIntance() {
		return new JDBCPro();
	}
	
	public void remove(int sno) {
		String sql="delete from student where sno=?";
		try {
			conn=getConn();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, sno);
			int n=ps.executeUpdate();
			System.out.println(n+"개의 데이터 삭제");
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			closedb(conn,ps,rs);
		}
	}
	
	public void modify(Student st) {
		String sql="update student set score1=?, score2=?, score3=? where sno=?";
		int[] scores=st.getScore();
		try {
			conn=getConn();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, scores[0]);
			ps.setInt(2, scores[1]);
			ps.setInt(3, scores[2]);
			ps.setInt(4, st.getSno());
			int n=ps.executeUpdate();
			System.out.println(n+"개 데이터 수정");
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			closedb(conn,ps,rs);
		}
	}
	
	public Student selectOn(String name) {
		Student st=null;
		String sql="select * from student where name=?";
		try {
			conn=getConn();
			ps=conn.prepareStatement(sql);
			ps.setString(1, name);
			rs=ps.executeQuery();
			
			if(rs.next()) {
				int sno=rs.getInt("sno");
				String name1=rs.getString("name");
				String major=rs.getString("major");
				int scores[]=new int[3];
				scores[0]=rs.getInt("score1");
				scores[1]=rs.getInt("score2");
				scores[2]=rs.getInt("score3");	
				st=new Student(name1, sno, major, scores);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			closedb(conn,ps,rs);
		}
		return st;
	}
	
	public ArrayList<Student> selectAll(){
		ArrayList<Student> list=new ArrayList<>();
		String sql="select * from student";
		try {
			conn=getConn();
			ps=conn.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next()) {
				int sno=rs.getInt("sno");
				String name=rs.getString("name");
				String major=rs.getString("major");
				int scores[]=new int[3];
				scores[0]=rs.getInt("score1");
				scores[1]=rs.getInt("score2");
				scores[2]=rs.getInt("score3");	
				Student st=new Student(name, sno, major, scores);
				list.add(st);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			closedb(conn,ps,rs);
		}
		
		return list;
	}
	
	public void insertdb(Student student) {
		String sql="insert into student(name, major, score1, score2, score3) "
				+ "values(?,?,?,?,?)";
		int[] scores=student.getScore();
		
		try {
			conn=getConn();
			ps=conn.prepareStatement(sql);
			ps.setString(1, student.getName());
			ps.setString(2, student.getMajor());
			ps.setInt(3, scores[0]);
			ps.setInt(4, scores[1]);
			ps.setInt(5, scores[2]);
			int n=ps.executeUpdate();
			System.out.println(n+"개 데이터 저장");		
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			closedb(conn, ps, rs);
		}
	}
	
	private Connection getConn() {
		Connection conn=null;
		String url="jdbc:mysql://localhost:3306/javadb";
		String user="pgm";
		String password="1234";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection(url,user,password);
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return conn;
	}
	private void closedb(Connection con, PreparedStatement ps, ResultSet rs) {
		try {
			if(rs!=null) rs.close();
			if(ps!=null) ps.close();
			if(con!=null) con.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
}






