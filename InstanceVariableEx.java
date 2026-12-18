package introduction.examples;

//Instance Variable or Object Variable

public class InstanceVariableEx {

	String b = "How are you";

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		InstanceVariableEx obj2 = new InstanceVariableEx();

		System.out.println(obj2.b);// Accessing instance variable without storing

		String d = obj2.b; // Storing Instance variable in a Container

		System.out.println(d);

	}

}
