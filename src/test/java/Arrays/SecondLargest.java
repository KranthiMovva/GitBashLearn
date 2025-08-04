package Arrays;

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		
	int a[]={47,29,6,56,37,18,56,5,2};
	int firstMax=0;
	int secondMax=0;
	for(int i=0;i<a.length;i++) {
	if	(a[i]>firstMax) {
		secondMax=firstMax;
		firstMax=a[i];
		
	}
	else if(a[i]>secondMax&&a[i]!=firstMax) {
		secondMax=a[i];
		
	}
	}
	System.out.println(secondMax);
	System.out.println(firstMax);
	
		
		
		
		
		
		
		
		
		
		
}}	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*int a[]= {1,3,5,16,8,13,25,11};
		int fmax=0;
		int smax=0;
		for(int i=0;i<a.length;i++) {
			System.err.println("i-----"+i);
			
			if(a[i]>fmax) {
				System.out.println("fmax= "+fmax);
				System.out.println("smax= "+smax);
				System.out.println("if ===>a[i]="+a[i]);
				
				smax=fmax;
				fmax=a[i];
				
				System.out.println("smax= "+smax);
				System.out.println("fmax= "+fmax);
			}
			else if(a[i]>smax &&a[i]!=fmax) {
				System.out.println("fmax= "+fmax);
				System.out.println("smax= "+smax);
				System.out.println("else ===>"+"smax= "+smax);
				
				smax=a[i];
				
				System.out.println("smax= "+smax);
				System.out.println("fmax= "+fmax);
				
			}
			
			System.out.println();
		}
		
		
		
		System.out.println("\n"+fmax);
		System.out.println(smax);
	}}*/
