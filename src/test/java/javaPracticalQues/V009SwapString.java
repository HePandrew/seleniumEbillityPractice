package javaPracticalQues;

public class V009SwapString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String x = "Mary";
		String y = "Hephziba ";
		
		//1.using 3rd variable
		/*String z = x;
		x=y;
		y=z;
		
		System.out.println("After swap1 = "+x+y);*/
		
		//2.using +
		x=x+y;
		y=x.substring(0, x.length()-y.length());
		x=x.substring(y.length());
		
		System.out.println("After swap = "+x+y);
	}

}
