package core.Interfaces;

public interface Interf1 {
	
	String NAME="Shivam";
	
	public int AGE=26;
	

	
	public final int SCORE=76;
	
	static void displayScore() {
	System.out.println(SCORE);	
	
	}
	
	default void method1() {
	System.out.println("Default method of interface1");
	}
	
	
	private void dispalyAge() {
		System.out.println(AGE);
		
	}
	
	

	

}
