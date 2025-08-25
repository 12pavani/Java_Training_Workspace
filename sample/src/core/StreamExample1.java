package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class StreamExample1 {

	public static void main(String[] args) {
		ArrayList<Employee> emplist = new ArrayList<Employee>();
		emplist.add(new Employee(302, "reactjs", 7000));
		emplist.add(new Employee(101, "sutherland", 5000));
		emplist.add(new Employee(201, "james gosling", 8000));
		
		List<Employee> salarywise = emplist.stream()
				.filter((emp)->emp.getSalary()>7000)
				.map((e)->e)
				.collect(Collectors.toList());
		
		salarywise.forEach((e)->System.out.println(e));
		Optional<Employee> emp1 = emplist.stream()
				.filter((emp)->emp.getCode()==201)
				.map(employee -> employee)
				.findFirst();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the code :");
		
		
		int intNumber = sc.nextInt();
		System.out.println("You entered :"+ intNumber);
		
		try {
			Optional<Employee> emp2 = emplist.stream()
					.filter((emp)->emp.getCode()==intNumber)
					.map(employee -> employee)
					.findFirst();
			if(emp2.isEmpty())
				throw new Exception("Employees details not found");
			System.out.println(emp2);
			
			
		}
		catch (Exception e){
			System.out.println(e.getMessage());
		}
		
		
		
		
		
		
		
//		if(emp2.isEmpty())
//			System.out.println("Employees details not found");
//		else 
//			System.out.println(emp2);

	}

}
