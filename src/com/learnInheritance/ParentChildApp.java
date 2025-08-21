package com.learnInheritance;
import java.util.*;


class Parent {
	
	public Parent() {
		System.out.println("Parent Constructor");
	}
}



class Child extends Parent{
	public Child() {
		System.out.println("Child Constructor");
	}
}


public class ParentChildApp {

	public static void main(String[] args) {
		System.out.println("Creating object of the parent class:");
		Parent p=new Parent(); // Call the Parent class
		System.out.println("Creating object of the child class:");
		Child ch=new Child();  // Call the Child class
	}
}
