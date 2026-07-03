package stringReversetesting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class arrayMerge {

	public static void main(String[] args) {
		
		int a[] = {3, 4,9,5,6,7};
		int b[] = {11, 13, 13, 14,15};
		
		//merge two array
		ArrayList<Integer> li = new ArrayList<Integer>();
		
		List<Integer> asList = new ArrayList<>(Arrays.asList(Arrays.stream(a).boxed().toArray(Integer[]::new)));
		
		List<Integer> listA = new ArrayList<>(Arrays.asList(Arrays.stream(b).boxed().toArray(Integer[]::new)));
		
		asList.addAll(listA);	
		
		System.out.println(asList);
		
		int arrayLength = a.length+b.length;
		System.out.println(arrayLength);
		
		List<Integer> asList2 = Arrays.asList(Arrays.stream(a).boxed().toArray(Integer[]::new));
	}
	

}
