package assignment2;
import java.util.Scanner;
public class DigiLocker {
	void digiLockerAnalyzer() {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter your security code");
		int securityCode = sc.nextInt();
		System.out.println("Original Code: "+securityCode);
		int rem =0, count =0, sum =0,  temp=0;
		boolean trigger = false;
		int array[] = new int[10];
		if(securityCode <= 0) {
		System.out.println(" The security code is invalid");	
			//break;
		}
		else if(securityCode>0) {
			while(securityCode%10>0) {
				rem = securityCode%10;
				if(rem ==5) {
					trigger = true;	
				}
				securityCode = securityCode/10;
			
			if(rem%2 == 0) {
				rem = rem*rem;
			}
			else {
				rem = rem*rem*rem;
			}
			array[count] = rem;
			count++;
			sum = sum+rem;
		}
			temp = sum;
			if(sum%2 == 0) {
				sum = sum/2;
			}
			else {
				sum = sum*3 + 1;
			}
			
		}
		System.out.print("Transformed code: ");
		for(int i=0;i<count;i++) {
			System.out.print(array[i] + ", ");
		}
		System.out.println();
		System.out.println("Transformed sum: "+temp+ " -->  final value: "+sum );
		
		if(sum<=50) {
			System.out.println("Security Level: weak");
		}
		else if(sum>=51 && sum<=150) {
			System.out.println("Security Level: Moderate");
		}
		else if(sum>=151 && sum<=300) {
			System.out.println("Security Level: Strong");
		}
		else {
			System.out.println("Security Level: Ultra Secure");
		}
		if(trigger) {
		System.out.println("Hidden Security Trigger Activated!");
		}
	}
	

}
