//package com.learnInheritance;
//

////// Without private data member

//class parent{
//	String eyeColor="Blue";
//	int accountId=765766576;
//	void displayParent() {
//		System.out.println("Inside the parent class");
//	}
//}
//class child extends parent{
//
//}
//public class CyclicInher {
//
//	public static void main(String[] args) {
//		// 
//		child ch=new child();
//		System.out.println(ch.eyeColor);
//		System.out.println(ch.accountId);
//		ch.displayParent();
//	}
//}



//package com.learnInheritance;

//////  ERROR with private data member

//class parent{
//	String eyeColor="Blue";
//	private int accountId=765766576;
//	void displayParent() {
//		System.out.println("Inside the parent class");
//	}
//}
//class child extends parent{
//
//}
//public class CyclicInher {
//
//	public static void main(String[] args) {
//		// 
//		child ch=new child();
//		System.out.println(ch.eyeColor);
//		System.out.println(ch.accountId);
//		ch.displayParent();
//	}
//}


package com.learnInheritance;

class parent{
	public parent() {
		System.out.println("Inside the parent class constructor");
	}
}
class child extends parent{
	public child() {
		super(); // take control from constructor to parent class constructor
		System.out.println("Inside the child class constructor");
	}
}
public class CyclicInher {

	public static void main(String[] args) {
		child ch=new child();
	}
}


