package ClassroomWorkArrays;

public class AverageArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,6,7,8,9,3};
		int sum=0;
		for(int i=0; i<arr.length; i++) {
			sum+=arr[i];
		}
		double average=(double)sum/arr.length;
		System.out.println("Average value of array:"+average);

	}

}
