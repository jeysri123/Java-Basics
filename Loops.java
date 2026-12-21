package introduction.examples;

public class Loops {

	public static void main(String[] args) {

		Loops obj = new Loops();

//		obj.forloop();

//		 obj.whileloop();

		obj.dowhile();
	}

	void forloop() {

		int start = 0;

		for (start = 10; start < 100; start++) {

			System.out.println("Hello " + start);
		}

		System.out.println("Hello " + start);
	}

	void whileloop() {
		int start = 0;
		while (start <= 10) {
			start++;
			System.out.println("Hello " + start);
			start++;
		}
	}

	void dowhile() {
		int start = 10;
		do {
			start++;
			start++;
			System.out.println(start);
		} while (start <= 20);

	}

}
