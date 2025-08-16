package javaPracticalQues;

public class V008SwapTwoIntegers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x= 3;
		int y= 17;
		
		System.out.println("Before swap = " +x+","+y);
		
		
	//1.using 3rd variable
		int t = x;
		x=y;
		y=t;
		
		System.out.println("After swap1 = " +x+","+y);
		
	//2.using + 
		x=x+y;
		y=x-y;
		x=x-y;
		
		System.out.println("After swap2 = " +x+","+y);
		
	//3.using *
		x=x*y;
		y=x/y;
		x=x/y;
		
		System.out.println("After swap2 = " +x+","+y);
	}

}
