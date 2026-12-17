package introduction.examples;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Operators obj= new Operators();
//		obj.arithmeticOperator();
		
//		obj.relationalOperator();
		
//		obj.logicalOperator();
		
//		obj.assignmentOperator();
		
		obj.unaryOperator();
		
		
		

	}
	
	void arithmeticOperator() {
		
		int a=10;
		int b=4;
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
	}
	
	void relationalOperator() {
		int a=387;
		int b=6236;
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println(a==b);
		System.out.println(a!=b);
	}
	
	void logicalOperator() {
		int age1=38;
		System.out.println(age1>18 && age1<=60);
		
		int age2=42;
		boolean VoterId=false;
		System.out.println(age2>=18 && VoterId==true);
		
		int age3=66;
		boolean working=false;
		System.out.println(age3>=18 || working==true);
		
		boolean view=true;
		System.out.println(!view);
		
	}
	
	void assignmentOperator() {
		int a=10;
		int b=5;
		
		System.out.println(a+=b); // 15
		a=10;
		b=5;
		System.out.println(a-=b); // 5
		a=10;
		b=5;
		System.out.println(a*=b); // 50
		a=10;
		b=5;
		System.out.println(a/=b); // 2
		a=10;
		b=5;
		System.out.println(a%=b); // 0
		a=10;
		b=5;
		System.out.println(b-=a); // -5
	}
	
	void unaryOperator() {
		int a=10;
		
		System.out.println(++a); // 11 a=11
		System.out.println(a++); // 11 a=12
		System.out.println(a--); // 12 a=11
		System.out.println(--a); // 10 a=10
	}
}
