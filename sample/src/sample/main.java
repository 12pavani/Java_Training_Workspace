package sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleDriver;

abstract class Shape{
	double length;
	double breath;
	double radius;
	
	Shape(double length, double breath) {
		this.length = length;
		this.breath = breath;
		this.radius = 0;
	}
	
	Shape(double radius) {
		this.radius = radius;
		this.length = 0;
		this.breath = 0;
	}
	
	abstract void findArea();
}

class Rectangle extends Shape {
	Rectangle(double length, double breath) {
		super(length, breath);
	}
	
	void findArea() {
		double area = length * breath;
		System.out.println("Area of rectangle is " + area);
	}
}

class Circle extends Shape {
	Circle(double radius) {
		super(radius);
	}
	
	void findArea() {
		double area = Math.PI * radius * radius ;
		System.out.println("Area of circle is " + area);
	}
}

public class main{
	public static void main(String[] args) {
		Rectangle rect = new Rectangle(5, 10);
		rect.findArea();
		
		Circle cr = new Circle(5);
		cr.findArea();
	}
}
