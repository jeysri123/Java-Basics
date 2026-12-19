package introduction.examples;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		TypeCasting.implicit();
		TypeCasting.explicit();

	}

	static void implicit() {

		// byte ---> short ---> char ---> int ---> float ---> long ---> double

		int a = 1;
//		String b=a;    string is not primitive so we can't use implicit here
		double b = a;
		char c = 'v';
		int d = c;
		int e = 1;
//		boolean f=e; it has no fixed size so boolean accepts true or false
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);

	}

	static void explicit() {
		// double ---> long ---> float ---> int ---> char ---> short ---> byte

		double a = 2109090910.902223;
		byte b = (byte) a;
		char c = (char) a;
		int d = (int) a;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);

	}
}
