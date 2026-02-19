package core.datatypes;

public class DataTypes {

	int num = 10;
	String name= "shivam";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DataTypes d = new DataTypes();

		int num2 = 10;
		String name2= new String("shivam");

		System.out.println(d.num == num2);
		name2.intern();
		System.out.println(d.name ==name2 );
		

	}

}
