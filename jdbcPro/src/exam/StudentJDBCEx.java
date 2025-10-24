package exam;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentJDBCEx {
	private Scanner sc=new Scanner(System.in);
	private ArrayList<Student> list=new ArrayList<>();
	
	private void save() {
		while(true) {
			System.out.println("이름,전공, 성적3개 입력");
			String name=sc.next();
			if(name.equals("exit"))
				break;
			String major=sc.next();
			int[] score=new int[3];
			for(int i=0; i<3; i++) {
				score[i]=sc.nextInt();
			}
			Student student=new Student(name, major,score);
			JDBCPro jdbc=JDBCPro.getIntance();
			jdbc.insertdb(student);
		}
	}
	private void search() {
		JDBCPro db=JDBCPro.getIntance();
		System.out.print("검색할 학생의 이름 입력>>");
		String name=sc.next();
		Student student=db.selectOn(name);
		student.display();
	}
	private void allShow() {
		JDBCPro db=JDBCPro.getIntance();
		ArrayList<Student> list=db.selectAll();
		
		for(int i=0; i<list.size();i++) {
			Student st=list.get(i);
			
			for(int j=0; j<list.size();j++) {
				Student sj=list.get(j);
				st.setRank(sj);
			}
			System.out.println(list.get(i));
		}
	}
	private void update() {
		System.out.println("이름, 성적3개 입력>>");
		String name=sc.next();
		int[] scores=new int[3];
		for(int i=0; i<scores.length;i++) {
			scores[i]=sc.nextInt();
		}
		
		JDBCPro db=JDBCPro.getIntance();
		Student st=db.selectOn(name);
		st.setScore(scores);
		db.modify(st);
	}
	private void remove() {
		System.out.println("학번입력");
		int sno=sc.nextInt();
		JDBCPro db=JDBCPro.getIntance();
		db.remove(sno);
	}
	private void run() {
		boolean flag=false;
		while(true) {
			System.out.println("1 저장.2 검색,3 전체보기 4 수정, 5 삭제,6 종료");
			int num =sc.nextInt();
			
			switch(num) {
			case 1:save(); break;
			case 2:search();break;
			case 3:allShow();break;
			case 4:update();break;
			case 5:remove();break;
			case 6: flag=true; break;
			default:System.out.println("입력요류");
			}
			if(flag)
				break;
		}
		System.out.println("프로그램 종료");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentJDBCEx st=new StudentJDBCEx();
		st.run();
		

	}

}
