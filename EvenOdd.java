import java.util.Scanner;

public class EvenOdd {
    public static void countEvenOdd(int[] arr){
        int even=0, odd = 0;
        for (int i=0; i<arr.length; i++){
            if (arr[i]%2==0)
                even++;
            else
                odd++;
        }
        System.out.println("Even numbers: "+even);
        System.out.println("Odd numbers: "+odd);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        if(n<0){
            System.out.println("Array cannot be created.");
            sc.close();
            return;
        }

        // if(n==0){
        //     System.out.println("Even numbers: 0");
        //     System.out.println("Odd numbers: 0");
        //     sc.close();
        //     return;
        // }

        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();

        countEvenOdd(arr);
        sc.close();
    }
}
