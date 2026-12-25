package pflabassignment2;
import java.util.*;
/**
 *
 * @author Microsoft
 */
public class Problem3 {
     public static void main(String[] args) {
        // TODO code application logic here
         Scanner input = new Scanner (System.in);
     int[][] arr=new int[5][5];
     int choice=0;
     do{
         try{
     System.out.println("\n===================== ARRAY MENU=====================");
       System.out.println("1. Enter Array Values \t9. Maximum \n2. Display Array Size\t10. Minimum \n3. Forward Traverse\t11. Row-Wise Sum"
        + " \n4. BackwardTraverse\t12. Column-Wise Sum \n5. Display Even Numbers\t13. Display only the top, bottom, left and right edge values "
        + " \n6.Display Odd Numbers\t14. Diagonal Value Sum  \n7. Sum of Even Numbers\t15. Prime Numbers Sum  \n8. Average\t\t16. Transpose \n17. Exit"); 
       System.out.println("\n===================== ARRAY MENU=====================");
       
       System.out.println("Enter Option Number: ");
       choice=input.nextInt();
       if(choice==17){
       
        System.out.println(" ========Program Ended======== ");
       }
       else{
       switch(choice){
           case 1:
           {
             Enter_Values(arr) ;
             break;
           }
           case 2:
           {
             Display_Size(arr);
             break;
           }
           case 3:
           {
             Forward_Traverse(arr);
             break;
           }
           case 4:
           {
             Backward_Traverse(arr);
             break;
           }
           case 5:
           {
             Even_Values(arr);
             break;
           }
           case 6:
           {
             Odd_Values(arr);
             break;
           }
           case 7:
           {
             Even_Sum(arr);
             break;
           }
           case 8:
           {
             Average(arr);
             break;
           }
           case 9:
           {
             Maximum(arr);
             break;
           }
           case 10:
           {
             Minimum(arr);
             break;
           }
           case 11:
           {
             Row_Sum(arr);
             break;
           }
           case 12:
           {
             Column_Sum(arr);
              break;
           }
           case 13:
           {
             Boundary_values(arr);
             break;
           }
           case 14:
           {
            Diagonal_Sum(arr);
             break;
           }
           case 15:
           {
             Prime_Sum(arr);
             break;
           }
           case 16:
           {
             Transpose(arr);
             break;
           }
           default:
           {
             System.out.println("Invalid Choice!! Please Select a Number between 1 to 17");
               break;
           }
       
       }}
         }
         catch (InputMismatchException e) {
                System.out.println("Invalid Input! Please Enter a Number");
                System.out.println(e.getMessage());
                input.nextLine();
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid Array Index");
                System.out.println(e.getMessage());
            }            
            catch (Exception e) {
                System.out.println("Invalid Input");
                System.out.println(e.getMessage());
            }
     }while(choice!=17);
     }
      public static void Enter_Values(int[][] arr) 
    {
           Scanner input=new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) 
        {
            for (int j = 0; j < arr.length; j++){ 
            System.out.print("Enter Value of index" + i +j+ ": ");
            arr[i][j] = input.nextInt();
            }
        }
    }
    public static void Display_Size(int[][] arr) 
    {
        System.out.println("Size of Array is: " + arr.length*arr.length);
    }
    public static void Forward_Traverse(int[][]arr) 
    {
        System.out.print("Your Entered Array in Forward Traverse is: \n");
        for (int i = 0; i < arr.length; i++) {
             for (int j = 0; j < arr.length; j++){ 
            System.out.print(arr[i][j] + "\t\t");
             }
             System.out.println();
        }
    }
    public static void Backward_Traverse(int[][] arr) 
    {
        System.out.print("Array in Backward Traverse: \n");
        for (int i = arr.length - 1; i >= 0; i--) {
             for (int j = arr.length-1; j >= 0; j--){ 
            System.out.print(arr[i][j] + "\t\t");
             }
             System.out.println();
        }
    }
    public static void Even_Values(int[][] arr) 
    {
        System.out.print("Even Values: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
            if (arr[i][j] % 2 == 0) {
                System.out.print(arr[i][j] + "  ");
            }
            }
        }
    }
    public static void Odd_Values(int[][] arr) 
    {
        System.out.print("Odd Values: ");
         for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
            if (arr[i][j] % 2 != 0) {
                System.out.print(arr[i][j] + "  ");
            }
            }
        }
    }
    public static void Even_Sum(int[][] arr) 
    {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
            if (arr[i][j] % 2 == 0) {
                sum = sum + arr[i][j];
            }
            }
        }
        System.out.println("Sum of Even Values: " + sum);
    }
    public static void Average(int[][] arr) 
    {
        int sum = 0;
        double average;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
            sum = sum + arr[i][j];
            }
        }
        average = (double) sum / (arr.length*arr.length);
        System.out.println("Average of Array: " + average);

    }
    public static void Maximum(int[][] arr) 
    {
        int max = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
            if (arr[i][j] > max) {
                max = arr[i][j];
            }
            }
        }
        System.out.println("Maximum Value: " + max);
    }

    public static void Minimum(int[][] arr) 
    {
        int min = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
            if (arr[i][j] < min) {
                min = arr[i][j];
            }
            }
        }
        System.out.println("Minimum Value: " + min);

    }
    public static void Row_Sum(int[][]arr){
    
        for (int i = 0; i <arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr.length; j++){ 
            
                sum = sum + arr[i][j];
            }
            System.out.println("Sum of Row "+(i+1)+" is: "+sum);
        }
    
    }
     public static void Column_Sum(int[][]arr){
    
        for (int j = 0; j < arr.length; j++) {
            int sum = 0;
            for(int i = 0; i <arr.length; i++){ 
            
                sum = sum + arr[i][j];
            }
            System.out.println("Sum of Column "+(j+1)+" is: "+sum);
        }
     }
     public static void Boundary_values(int[][]arr){
    for (int i = 0; i <arr.length; i++) {
            for (int j = 0; j < arr.length; j++){ 
                if(i==0||j==0||i==arr.length-1||j==arr.length-1)
                {
                 System.out.print(arr[i][j]+"\t");
                }
                else{
                System.out.print("\t");
                }
            }
            System.out.println();
            }
     }
     public static void Diagonal_Sum(int[][]arr){
      int sum=0;
      System.out.println("Diagonal Values are: ");
        for (int i = 0; i <arr.length; i++) {
              System.out.print(arr[i][i]+"\t");
              sum=sum+arr[i][i];
            }
            System.out.println("Sum of Diagonal Values is: "+sum);
            }
     public static void Prime_Sum(int[][]arr){
      int sum=0;
       for (int i = 0; i <arr.length; i++) {
          for (int j = 0; j < arr.length; j++){ 
          int count=0;
            for(int n=1;n<=arr[i][j];n++)
            {                    
              if(arr[i][j]%n==0)
              {
              count++;
             }         
            }
          if(count==2){
          sum=sum+arr[i][j];
          }
            }
            
            }
       System.out.println("Sum of Prime numbers is: "+sum);
     }
     public static void Transpose(int [][] arr){
     
        for (int j = 0; j < arr.length; j++) {
            for(int i = 0; i <arr.length; i++){ 
             System.out.print(arr[i][j]+ "\t");
            }
            System.out.println();
        }
     }    
}
