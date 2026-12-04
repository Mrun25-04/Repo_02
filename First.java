package Practice;

import java.util.Arrays;

public class First {
	
	
	public static void main(String[] args) {
		int []arr = {3, 5, 7, 1, 9};
		int left = 0;
		int right = arr.length - 1;
		
		while(left<right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			
			left++;
			right--;
		}
		
		System.out.println("The reverse array: "+ Arrays.toString(arr));
	
	}	

}
