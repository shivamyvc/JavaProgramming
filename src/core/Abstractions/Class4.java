package core.Abstractions;

public class Class4 extends Class3 {

	@Override
	public void method3() {
		// TODO Auto-generated method stub

		System.out.println(
				"Class4 is extend abstract class 3 - extending normal conrete class 2 is extending abstract class 1");

	}

	public static void main(String[] args) {
		Class4 c4 = new Class4();

		c4.method1();
		c4.method3();
		System.out.println("Object class 4 and refernece of class2");
		Class2 c2 = new Class4();

		c2.method1();

		System.out.println("Object class 4 and refernece of abstarct class1");
		Class1 c1 = new Class4();

		c1.method1();

		System.out.println("Object class 4 and refernece of abstarct class3");
		Class3 c3 = new Class4();
		c3.method1();
		c3.method3();
		
		
		System.out.println("Object class 2 and refernece of abstarct class4");
		Class4 c5 = (Class4) new Class2();
//		c5.method1();
//		c5.method3();
		
		if (c3 instanceof Class1 ) {
		    // Java automatically creates 'c5' and casts it for you here
		    System.out.println(" C3 is object of class1");
		}
		
		
		
	}

}
