package core;

import java.util.ArrayList;
import java.util.Collections;

public class EmployeeList {

	public static void main(String[] args) {
		ArrayList<Employee> emplist = new ArrayList<Employee>();
		emplist.add(new Employee(302, "reactjs", 7000));
		emplist.add(new Employee(101, "sutherland", 5000));
		emplist.add(new Employee(201, "james gosling", 8000));
		Collections.sort(emplist);
		for(Employee emp : emplist) 
//			System.out.println(emp.getCode() + " "+emp.getEmpname()+ " " + emp.getSalary());
			System.out.println(emp);
		
		// namewise sorting
		System.out.println();
		Collections.sort(emplist, (emp1, emp2) -> {
			return emp1.getEmpname().compareTo(emp2.getEmpname());
		});
		for(Employee emp : emplist)
			System.out.println(emp);
		
	
		
		
		
		
		System.out.println();
		Collections.sort(emplist, (emp1, emp2) -> {
			return (int) (emp2.getSalary() - emp1.getSalary());
		});
		for(Employee emp : emplist)
			System.out.println(emp.getSalary());
	}

}
