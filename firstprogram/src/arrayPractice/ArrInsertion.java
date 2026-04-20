package arrayPractice;

public class ArrInsertion {

	public static void main(String[] args) {
     int[] arr= {10,20,30,40,50};
    int  indexpos=2;
    int element=100;
     
    //1. Create new Array
    int[] newArray=new int[arr.length+1];
    
     //2.copy-paste old array to new arry till indexpos-1
    
    for(int i=0;i<indexpos;i++) {
    	newArray[i]=arr[i];
    	
    //3. insert
    	newArray[indexpos]=element;
    }
    //pending element
    for(int i=indexpos;i<arr.length;i++) {
    	newArray[i+1 ]=arr[i];
    }
    
    for(int no:newArray) {
    	System.out.print(no+" ");
    }
     
	}

}
