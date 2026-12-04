package Practice;

public class Pract1 {

	public static void main(String[] args) {
		int [] arr = {2, 3, 4, 4, 4, 5, 8, 5};
		int target = 5;
		int a = arr.length;
		int first = 0;
		int last = 0;
		int totalcount = 0;
		boolean found = false;
		
		
		for(int i = 0 ; i<a ; i++) {
			if(arr[i] == target) {
				if(!found ) {
					first = i ; 
					found = true ;
					
				}
				last = i;
				totalcount++;
			}
			
		}
		
		if(found) {
			System.out.println("The First occurunce: "+target+" is at index: " +first);
			System.out.println("The last occurunce: "+target+" is at index: " +last);
			System.out.println("The total occurunce: "+target+" is at index: " +totalcount);
			
		}
	 else {
		System.out.println("Target " + target + " was not found in the array.");
	}
		
		
		

	}

}
