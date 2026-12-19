package introduction.examples;

public class Null {

	public static void main(String[] args) {

		Null obj = new Null();
		obj.nul();

	}

	void nul() {

//		int a=null;   primitive can't be null 
		String b = null; // non primitive can be null
		System.out.println(b);
	}

}
