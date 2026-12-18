package introduction.examples;

public class StaticVariableEx {

	static String c = "This is Static Variable";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * StaticVariableEx obj3=new StaticVariableEx(); String e=obj3.c;
		 * System.out.println(e); there is no need to create object for static variable.
		 * We can directly print using ClassName.staticVariableName
		 */

		System.out.println(StaticVariableEx.c);

	}

}
