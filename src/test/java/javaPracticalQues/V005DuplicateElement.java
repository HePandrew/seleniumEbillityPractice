package javaPracticalQues;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class V005DuplicateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input[] = {"selenium", "playwright", "javascript", "c", "java", "c"}; 
		
		//1.comparison method -- worst method
		for(int i=0; i<input.length; i++) {
			for(int j=i+1; j<input.length;j++) {
				if(input[i].equals(input[j])) {
					System.out.println("Duplicate element is - "+input[i]);
				}
			}
		}
		
		//2.hashset method
		Set<String> set = new HashSet<String>();
		for(int i=0;i<input.length;i++) {
			if(set.add(input[i])==false) {
				System.out.println("Duplicate (set) element is - "+input[i]);
			}
		}
		
		
		//3.hashmap method
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		for(String name:input) {
			Integer count = map.get(name);
			if(count==null) {
				map.put(name, 1);
			}
			else {
				System.out.println("Duplicate (map) element is - "+name);
			}
		}

	}

}
