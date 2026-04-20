package arrayPractice;

public class ArrUpdate {

	public static void main(String[] args) {
     int[]arr= {10,20,30,40};
     int indexpos=2;
     int element=100;
     
     arr[indexpos]=element;
     
     for(int no:arr) {
    	 System.out.print(no+" ");
     }
	}

}
