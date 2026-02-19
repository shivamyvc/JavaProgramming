package core.Interfaces;

import static core.Interfaces.Interf1.NAME;

 final class Class1 implements Interf1, Interf2{
	final int x;
	int c1AGe;
	
	public Class1() {
		this.x=0;
	}
	public static void main(String[] args) {
		Interf1.displayScore();
		
		Class1 c1= new Class1();
		System.out.println(NAME);
		
		

	}

	
	
}
