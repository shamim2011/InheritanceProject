package com.learnInheritance;
import java.util.*;

class Robbot{
	public void Talk() {
		System.out.println("Robbot can talk");
	}
	public void Walk() {
		System.out.println("Robbot can walk");
	}
	public void Charge() {
		System.out.println("Robbot can charge");
	}
}

class ChefRobbot extends Robbot{
	public void Cook() {
		System.out.println("Chef Roboot can cooking");
	}
}

class DoctorRobbot extends Robbot{
	public void surgery() {
		System.out.println("Doctor Roboot can do surgery");
	}
}

class TeacherRobbot extends Robbot{
	public void teach() {
		System.out.println("Teacher Roboot can teaching");
	}
}

public class HierarchichalApp {

	public static void main(String[] args) {
		// 
		ChefRobbot cg=new ChefRobbot();
		cg.Talk();cg.Walk();cg.Charge();cg.Cook();
		System.out.println("---------------------------");
		
		DoctorRobbot dr=new DoctorRobbot();
		dr.Talk();dr.Walk();dr.Charge();dr.surgery();
		System.out.println("---------------------------");
		
		TeacherRobbot tr=new TeacherRobbot();
		tr.Talk();tr.Walk();tr.Charge();tr.teach();
		System.out.println("---------------------------");
		

	}

}
