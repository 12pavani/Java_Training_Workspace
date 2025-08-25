package core;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentResults {
	public static void main(String[] args) {
		ArrayList<Student> res = new ArrayList<Student>();
		res.add(new Student(101, "sutherland", 55, 78.6, 65));
		res.add(new Student(201, "divyaShree", 67.5, 89, 90.7));
		Scanner sc = new Scanner(System.in);
		for(int i=0; i<2; i++) {
		res.add(new Student(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble()));
	}
		for(Student score : res) {
			System.out.println(score.getRegno()+ " "+ score.getStudentname()+ " "+ score.getSub1()+ " " + score.getSub2() + " " + score.getSub3());
			double total = score.getSub1() + score.getSub2() + score.getSub3();
			double avg = total/3.0;
			if(avg >= 40) {
				System.out.println("pass");
			}else {
				System.out.println("fail");
			}
  		}
		
	};
}