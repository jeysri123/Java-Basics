package introduction.examples;

import java.util.Arrays;

public class ArrayBuildInMethods {

	public static void main(String[] args) {

		ArrayBuildInMethods obj = new ArrayBuildInMethods();

		obj.toStringA();
//		int [] a= {1,2,3};
//		int[] arr = {10, 20, 30};
//		System.out.println(Arrays.toString(arr));
		String a = "100";
		System.out.println(50 + a);

	}

	void toStringA() {

		int[] a = { 1, 2, 3 };
		System.out.println(Arrays.toString(a));
		int[] arr = { 10, 20, 30 };
		System.out.println(Arrays.toString(arr));
	}

}
