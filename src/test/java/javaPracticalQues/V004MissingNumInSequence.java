package javaPracticalQues;

public class V004MissingNumInSequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {-1,0,1,2,3,4,6,7,8,9};
		int b = a.length;
		int sum=0;
		int mul=0;
		
		for(int j=0;j<b;j++) {
			mul = mul+a[j];
		}
		
 		
 		
 		for(int i=a[0]; i<=a[b-1];i++) {
 			sum = sum+i;
 		}
 		System.out.println(sum-mul);

	}

}
