package Com.Rev.Programs;

public class callByReferance {

	public static void main(String[] args) {
		int arr1[]= {10,20,30};
		int arr2[]=arr1;
		arr2[0]=40;
		System.out.println(arr1[0]);
		System.out.println(arr2[0]);
		//both A and B pointing same array in memeory.
		
		

	}

}
