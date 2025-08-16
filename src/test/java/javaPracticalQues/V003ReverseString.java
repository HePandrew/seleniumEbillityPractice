package javaPracticalQues;

public class V003ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//1.generic method
		String input= "izhpeH";
		int count = input.length();
		String rev="";
		
		for(int i=count-1; i>=0; i--) {
			rev = rev+input.charAt(i);
		}
		System.out.println("output: - "+rev);
		
		//2.buffer method
		StringBuffer sb = new StringBuffer(input);
		System.out.println("output: - "+sb.reverse());

		}

}
