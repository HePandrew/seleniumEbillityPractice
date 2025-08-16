package javaPracticalQues;

public class V016PrimeNumber {
	
	public static boolean isPrimeNumber(int input) {
		if(input<=1) {
			return false;
		}
		
		else {
			for(int i=2;i<input;i++) {
				if(input % i==0) {
					return false;
				}	
			}	
		}
		return true;
		
	}
	
	public static void PrimeSeries(int input) {
		for(int i=1;i<=input;i++) {
			if(isPrimeNumber(i)) {
				System.out.println(i+" - is a prime number" );
			}
		}
		
	}

	public static void main(String[] args) {
		int numb = 100;
		//System.out.println(isPrimeNumber(numb));
		PrimeSeries(numb);
		
		

	}

}
