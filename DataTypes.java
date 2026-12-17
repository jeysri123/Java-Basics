package introduction.examples;

public class DataTypes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DataTypes obj=new DataTypes();
		obj.display();
		
		

	}
	void display() {
		
		//----------> Primitive DataType <------------
		
		
		//----NUMERIC DATA-----
		
		//byte  -128 to 127
		byte a = 123; 
		System.out.println(a);
		
		//short
		short b=22323;
		System.out.println(b);
		
		//int
		int c=723982223;
		System.out.println(c);
		
		//long
		long d=7239878209726777772L;
		System.out.println(d);
		
		//-----NON-NUMERIC DATA-----
		
		//boolean
		boolean e=true;
		System.out.println(e);
		
		boolean f=false;
		System.out.println(f);
		
		//character - within ''
		char g='h';
		System.out.println(g);
		
		
		//----------------> NON-PPRIMITIVE <---------------	
		
		//String within -""
		
		String h="This is String Datatype";
		System.out.println(h);
		
		//Array within -{}
		
		int[] i= {1,2,3,4,5};
		System.out.println(i);
		
		
	}

}
