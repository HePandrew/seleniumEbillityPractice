package javaPracticalQues;

public class V001ReverseInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int inp = 84196920;
		
		//2.String buffer
		String phaInp = Integer.toString(inp);
		StringBuffer sb = new StringBuffer(phaInp);
		System.out.println(sb.reverse());
		
		//1.algo method
		int out = 0;
		while(inp !=0) {
			out = out*10 + inp%10;
			inp=inp/10;
		}
		System.out.println("Alog output: - "+out);
	}

}
