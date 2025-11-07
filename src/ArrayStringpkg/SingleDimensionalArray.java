package ArrayStringpkg;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]=new int[5];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;
		//random access
		System.out.println(arr[3]);
		//sequential access
		for(int i=0; i<5; i++) {
			System.out.println(arr[i]);
		}
		//declaration with initialization
		  int a[]= {1,2,3,4,5,6,7};
		System.out.println(a[3]);
		
		for(int i=0;i<7; i++) {
			System.out.println(a[i]);
		}
		for(int data : a) { 
			System.out.println("Datas"+data);
			
		}

	}
     
}
