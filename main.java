import java.util.Scanner;
public class main{
    public static void main(String[] args) {

        Scanner Scanner =new Scanner(System.in);
       boolean is_found = false;
        int size;
        int[] numbers;
        int sum=0;
        int key;
        int max;
        int min;
        int choice;
        
       
        System.out.print("enter the size of the array: ");
        size = Scanner.nextInt();
        numbers = new int[size];




       System.out.println("1. to print elements of the array");
       System.out.println("2. to find addition of all elements in the array");
       System.out.println("3. to find an element in the array ");
       System.out.println("4. to find a maximum number in the array");
       System.out.println("5. to find a minimum number in the array");

       System.out.println("enter your choice: ");
       choice= Scanner.nextInt();

       System.out.println("enter the elements of the array");
       for(int i=0;i<size;i++){
        numbers[i]= Scanner.nextInt();
       }

       switch(choice){
        case 1 : System.out.println("elements in the array are: ");
                 for(int number: numbers){
                   System.out.print(number+ " ");
                    }

        case 2:  for(int i=0;i<size;i++){
        sum += numbers[i];
       }

       System.out.printf("addition of all the elements in the array is: %d \n",sum);  
       
       case 3: System.out.println("enter an element to find in the array: ");
       key= Scanner.nextInt();

       for(int i=0;i<size;i++){
        if(numbers[i]==key)
            is_found= true;
       }

       if(is_found){
        System.out.println("element found in the array");
       }else{
        System.out.println("element not found in the array");
       }

       case 4: 
       max= numbers[0];
       for(int i=0;i<size;i++){
        if(max<numbers[i]){
            max= numbers[i];
        }
       }

       System.out.printf("maximum number in the array is: %d\n",max);

    case 5:
         min= numbers[0];
          for(int i=0;i<size;i++){
        if(min>numbers[i]){
            min= numbers[i];
        }
    }

       System.out.printf("minimum number in the array is: %d",min);

       }

       
 
    }
}