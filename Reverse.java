import java.util.Scanner;

public class Reverse{

    public static void reverseArray(int[] arr){
        int temp=0;
        for (int i = 0; i < arr.length/2; i++){
            temp = arr[i];
            arr[i] = arr[arr.length-1-i];
            arr[arr.length-1-i] = temp;
        }
    }

    public static void twoPointerReverseArray(int[] arr){
        int left = 0;
        int right = arr.length-1;

        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args){

        Scanner sc =  new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        if(n < 0){
            System.out.println("Array cannot be created.");
            sc.close();
            return;
        }

        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");

        for(int i = 0; i < arr.length; i++)
            arr[i] = sc.nextInt();

        //reverseArray(arr);
        twoPointerReverseArray(arr);

        System.out.println("The reverse of the array is: ");

        for(int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");

        sc.close();
    }
}