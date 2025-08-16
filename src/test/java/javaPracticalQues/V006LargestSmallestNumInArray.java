package javaPracticalQues;

public class V006LargestSmallestNumInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int input [] = {85284,45,6,2,65,-45};
		
		int largest = input[0];
		int smallest = input[0];
		
		for(int i=1;i<input.length;i++) {
			if(input[i]>largest) {
				largest = input[i];
			}
			else if(input[i]<smallest) {
				smallest = input[i];
			}
		}
		System.out.println("Largest nmber is : "+largest);
		System.out.println("Smallest number is : "+smallest);
	}

}
