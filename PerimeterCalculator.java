package com.codegnan.OOP;

public class PerimeterCalculator {

	public static double rectanglePerimeter(double length,double width) {
		return 2*(length+width);
	}
	public static double squarePerimeter(double side) {
		return 4*side ;
	}
	public static double circlePerimeter(double radius) {
		return 2*Math.PI*radius;
	}
	public static double trianglePerimeter(double a,double b,double c) {
		return a+b+c;
	}
	public static double parallelogramPerimeter(double base,double side) {
		return 2*(base+side);
	}
	public static void main(String[] args) {
		System.out.println(rectanglePerimeter(10,5));
		System.out.println(squarePerimeter(6));
		System.out.println(circlePerimeter(7));
		System.out.println(trianglePerimeter(3,4,5));
		System.out.println(parallelogramPerimeter(8,5));
	}

}
