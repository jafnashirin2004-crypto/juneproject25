package ClassroomWorkArrays;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {11,12,13,14,15};
		int n=arr.length;
		int rev[]=new int[n];
		for(int i=0; i<n; i++) {
			rev[i]=arr[n - 1 - i];
		}
		System.out.println("\nRevesed Arrays:");
		for(int num:rev) {
			System.out.print(num + " ");
		}

	}

}
