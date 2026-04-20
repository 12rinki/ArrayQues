package arrayPractice;

public class ArrDeletion {

	public static void main(String[] args) {
     int[]arr= {101,102,103,104};
     
     int indexpos=1;
      
     //create new Array
     int[]newArry=new int[arr.length-1];
     
     int j=0;
     for(int i=0;i<arr.length;i++) {
    	 if(i==indexpos) {
    		 continue;
    	 }
    	 newArry[j]=arr[i];
    	 j++;
     }
     for(int no:newArry) {
    	 System.out.print(no+" ");
     }
     
	}

}
