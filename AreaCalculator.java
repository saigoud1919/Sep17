package com.codegnan.OOP;

public class AreaCalculator {

	public static double rectangleArea(double length,double width) {
		return length*width;
	}
	public static double circleArea(int radius) {
		return 3.14*radius*radius;
	}
	public static double squareArea(double side) {
		return side*side;
	}
	public static double triangleArea(double base,double height) {
		return 0.5*base*height;
	}
	public static double trapezoidArea(double base1,double base2,double height) {
		return 0.5*(base1+base2)*height;
	}
	public static double parallelogramArea(double base,double height) {
		return base*height;
	}
	public static void main(String[] args) {
		AreaCalculator area=new AreaCalculator();
		System.out.println("Area of Rectangle:"+ area.rectangleArea(10,5));
		System.out.println("Area of Circle:"+ area.circleArea(7));
		System.out.println("Area of Square:"+ area.squareArea(4));
		System.out.println("Area of Triangle:"+ area.triangleArea(6,8));
		System.out.println("Area of Trapezoid:"+ area.trapezoidArea(5,7,4));
		System.out.println("Area of Parallelogram:"+ area.parallelogramArea(8,5));

	}

}

