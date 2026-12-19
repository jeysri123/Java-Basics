package introduction.examples;

public class WrapperClass {

	public static void main(String[] args) {

		WrapperClass obj = new WrapperClass();

//		obj.autoboxing();
//		obj.withoutAutoboxing();
//		obj.unboxing();
//		obj.withoutAutomaticUnboxing();
		obj.parsingMethod();

	}

	void autoboxing() {

		// conversion primitive to wrapper class implicitly / automatically
		int a = 10;
		Integer b = a;
		System.out.println(a);
		System.out.println(b);
		char c = 'a';
		Character d = c;
		System.out.println(c);
		System.out.println(d);

	}

	void withoutAutoboxing() {
		// conversion primitive to wrapper class explicitly // done by coder
		int a = 190;
		Integer b = Integer.valueOf(a);
		System.out.println(a);
		System.out.println(b);
		char c = 'j';
		Character d = Character.valueOf(c);
		System.out.println(c);
		System.out.println(d);
	}

	void unboxing() {

		Double a = 1821.2199821;
		double b = a;
		System.out.println(a);
		System.out.println(b);

		Byte c = 12;
		byte d = c;
		System.out.println(c);
		System.out.println(d);

	}

	void withoutAutomaticUnboxing() {
		Integer number = 100;
		int value = Integer.valueOf(number);
		System.out.println(number);
		System.out.println(value);

		Short n1 = 28300;
		short v1 = Short.valueOf(n1);
		System.out.println(n1);
		System.out.println(v1);

	}

	void parsingMethod() {
		String money = "27723787";
		int money1 = Integer.parseInt(money);
		System.out.println(money);
		System.out.println(money1);

		String percentage = "727.92";
		float percentage1 = Float.parseFloat(percentage);
		System.out.println(percentage);
		System.out.println(percentage1);

		String married = "False";
		boolean married1 = Boolean.parseBoolean(married);
		System.out.println(married);
		System.out.println(married1);

//		

	}
}
