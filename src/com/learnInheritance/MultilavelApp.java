package com.learnInheritance;
class Animal{
	public void sleep() {
		System.out.println("Animal is sleeping");
	}
}


class Harbivorous extends Animal{
	public void eat() {
		System.out.println("Harbivorous is eating grass");
	}
}


class Horse extends Harbivorous{
	public void run() {
		System.out.println("Horse is running fast");
	}
}


public class MultilavelApp {

	public static void main(String[] args) {
		// Calling the only horse class
		Horse hr=new Horse();
		hr.sleep();hr.eat();hr.run();
	}
}
