import java.util.Scanner;

public class Smallest {
    public static int findSmallest(int[] arr){
        int small = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i]<small){
                small = arr[i];
            }
        }
        return small;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        if (n==0){
            System.out.println("Array is empty so there is no smallest element.");
            sc.close();
            return;
        }

        if (n<0){
            System.out.println("Array cannot be created.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");

        for(int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int small = findSmallest(arr);

        System.out.println("Smallest: "+small);
        
        sc.close();
    }
}
