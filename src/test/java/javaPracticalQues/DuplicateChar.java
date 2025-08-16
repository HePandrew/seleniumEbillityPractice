package javaPracticalQues;

import java.util.HashSet;
import java.util.Set;

public class DuplicateChar {
	
	//interview question to find the duplicate characters in the string
	
	public static void main(String[] args) {
		String inp  = "Aaaa Bc bbb dee";
		String output = "";
		//String t1 ="";
		//String t2 = "";
		
		for(int i =0;i<inp.length();i++) {
			char t1 = inp.charAt(i);
			for(int j=i+1;j<inp.length();j++) {
				char t2 = inp.charAt(j);
				if(t1==t2) {
					output = output + inp.charAt(j);
				}
			}
		}
		//System.out.println(output);
		String t1 =output.replaceAll(" ", "");
		String [] t2 = t1.split("");
		Set<String> st = new HashSet<String>();
		for(int k =0; k<t2.length;k++) {
			st.add(t2[k]);
		}
		System.out.println(st);
	}

}
