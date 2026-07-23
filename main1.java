
import java.util.Scanner;

public class main1{
    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);

        int size;
        int key;
        
        System.out.println("enter the size of the array:");
        size = scanner.nextInt();

        System.out.println("enter the elements of array: ");

        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]= scanner.nextInt();
            
        }
        System.out.println("enter the element to find in the array: ");
        key= scanner.nextInt();

        int index= BinarySearch(arr, size, key);

        if(index==-1){
            System.out.println("element not found in array");
        }else{
            System.out.println("element found at index "+ index);
        }

        scanner.close();
    }

    public static int BinarySearch(int arr[],int size,int key){
        int low=0;
        int high= size-1;

        while(low<=high){
            int middle= low+ (high-low)/2;
            int value= arr[middle];
            if(value<key){
                low= middle+1;
            }else if(value>key){
                high= middle-1;

            }else {
                return middle;
            }
        }

        return -1;
    }
    
}
