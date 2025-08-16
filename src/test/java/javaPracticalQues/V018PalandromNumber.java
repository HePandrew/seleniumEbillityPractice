package javaPracticalQues;

public class V018PalandromNumber {

	public static void main(String[] args) {
		int input = 10566501;
		
		int sum=0;
		int temp=input;
		
		while(temp>0) {
			sum = sum*10 + temp%10;
			temp=temp/10;
		}
		
		if(sum==input) {
			System.out.println("Given number is palandrome");
		}
		else {
			System.out.println("No");
		}

	}

}
