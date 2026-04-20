package firstprogram;
import java.util.Scanner;

public class primeNum {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		System.out.println("enter the no.");
		int Num=s.nextInt();
		int  Count=0;
		
		for (int i=1;i<=100;i++) {
			
		
		for(int j=1 ;j<=Num;j++) {
			
			if(Num%j==0) {
				Count=Count+1;
			}
			
			}
			
		
		if(Count==2) {
			System.out.println("Its prime" + i);
		}
		else {
			Count=0;
			//System.out.println("Not prime");
		}
			
		}
		
	}

}
