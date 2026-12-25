package pflabassignment2;
import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
        // TODO code application logic here
     Scanner input = new Scanner(System.in);
     int[] arr = new int[20];
     int choice = 0;
     do {
      try { 
       System.out.println("\n========== ARRAY MENU ==========");
       System.out.println("1. Enter Array Values \n2. Display Array Size \n3. Forward Traverse \n4. BackwardTraverse \n"
        + "5. Display Even Numbers \n6.Display Odd Numbers \n7. Sum of Even Numbers \n8. Average\n9. Maximum\n10. Minimum \n11. Exit");                
       System.out.println("\n========== ARRAY MENU ==========");
       
       System.out.print("Enter the option no.: ");
       choice = input.nextInt();
        if (choice == 11) 
        {
        System.out.println("=========Program Ended=========");
        }
        else {
          switch (choice) {
                case 1:
                {
                  Enter_Values(arr);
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
                   default:
                   {
                    System.out.println("Invalid Choice!! Please select a number between 1 to 11");
                    break;
                   }
                   }
                }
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
        } while (choice != 11);
    }

    public static void Enter_Values(int[] arr) 
    {

        for (int i = 0; i < arr.length ; i++) 
        {
            Scanner input=new Scanner(System.in);
            System.out.print("Enter Value of index" + i + ": ");
            arr[i] = input.nextInt();
        }
    }
    public static void Display_Size(int[]arr) 
    {
        System.out.println("Size of Array is: " + arr.length);
    }
    public static void Forward_Traverse(int[] arr) 
    {
        System.out.print("Your Entered Array in Forward Traverse is: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "  ");
        }
    }
    public static void Backward_Traverse(int[] arr) 
    {
        System.out.print("Array in Backward Traverse: ");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + "  ");
        }
    }
    public static void Even_Values(int[] arr) 
    {
        System.out.print("Even Values: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + "  ");
            }
        }
    }
    public static void Odd_Values(int[] arr) 
    {
        System.out.print("Odd Values: ");
        for (int i = 0; i < arr.length; i++){
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + "  ");
            }
        }
    }
    public static void Even_Sum(int[] arr) 
    {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                sum = sum + arr[i];
            }
        }
        System.out.println("Sum of Even Values: " + sum);
    }
    public static void Average(int[] arr) 
    {
        int sum = 0;
        double average;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        average = (double) sum / arr.length;
        System.out.println("Average of Array: " + average);

    }
    public static void Maximum(int[] arr) 
    {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Maximum Value: " + max);
    }

    public static void Minimum(int[] arr) 
    {
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Minimum Value: " + min);

    }

}
