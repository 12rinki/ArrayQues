package firstprogram;

public class palingdromeNo {

	public static void main(String[] args) {

		int no=121;
		int temp=no ,rev=0 ,rem;
		
		while(temp!=0) {
			rem=temp%10;
			rev=rev*10+rem;
			temp=temp/10;
		}
		if(no==rev) {
			System.out.println(no +"  is palinfrome number");
		}
		else {
			System.out.println(no +"  is not palinfrome number");

		}
		
		
		
	}

}
