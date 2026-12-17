package introduction.examples;

public class ConditionalStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConditionalStatement obj=new ConditionalStatement();
		
//		obj.ifCondition();
		
//		obj.ifElseCondition();
		
//		obj.ternanaryOperator();
		
//		obj.nestedIf();
		
//		obj.elifCondition();
		
		obj.switchCondition();
		

	}
	
	void ifCondition() {
		
		int age=28;
		System.out.println("Start...");
		if(age>=18) {
			System.out.println("Eligable to vote");
		}
		System.out.println("End...");
			
	}
	
	void ifElseCondition() {
		
		int age=15;
		System.out.println("Start...");
		if(age>=18) {
			System.out.println("Eligable to vote");
		}else {
			System.out.println("not eligable to vote");
		}
		System.out.println("End...");
	}
	
	void ternanaryOperator() {
		
		int a=10;
		String result=a<10 ? "This is if/true block" : "This is else/false block";
		System.out.println(result);
	}
	
	void nestedIf() {
		int age=45;
		boolean male=false;
		if(age>=21) {
			System.out.println("yes, major");
			if(male) {
				System.out.println("It is a man");
			}else {
				System.out.println("It is a woman");
			}
			
		}else {
			System.out.println("no, mior");
		}
	}
	
	void elifCondition() {
		int Grade=50;
		
		if(Grade>90) {
			
			System.out.println("GRADE A");
		
		}else if(Grade>80) {
			
			System.out.println("GRADE B");
		
		}else if(Grade>70) {
			
			System.out.println("GRADE C");
			
		}else if(Grade>60) {
			
			System.out.println("GRADE D");
			
		}else if(Grade>=50) {
			
			System.out.println("GRADE E");
			
		}else{
			System.out.println("Fail");
		}
	}
	
	void switchCondition() {
		
		String day="Sat";
		
		switch(day) {
		case "Mon":
			System.out.println("Working day");
			break;
		case "Tues":
			System.out.println("Working day");
			break;
		case "Wed":
			System.out.println("Working day");
			break;
		case "Thurs":
			System.out.println("Working day");
			break;
		case "Fri":
			System.out.println("Working day");
			break;
		case "Sat":
			System.out.println("Holiday");
			break;
		case "Sun":
			System.out.println("Holiday");
			break;
		default:
			System.out.println("Invalid");
		}
		
	}

}
