package firstprogram;

public class evenODD {

	public static void main(String[] args) {

		int no=56747;
		int rem,rev=0;
		
		while(no !=0) {
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
			
		}
		System.out.println("print no:"+ rev);
		 
	}

}
