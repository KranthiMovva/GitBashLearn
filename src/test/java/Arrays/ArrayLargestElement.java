package Arrays;

public class ArrayLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[]= {2,3,6,8,9,4,3};
int max=0;
for(int i=0;i<=a.length-1;i++) {
	if(a[i]>max) {
	max=a[i];
	}
	}
System.out.println(max);
	}
}
