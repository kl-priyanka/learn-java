import java.util.Scanner;

public class Arrays{

    public static int LargestNum(int[] arr){
        int largest = arr[0];
        for (int i=1;i<arr.length;i++){
            if(largest<arr[i]){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n<1){
            System.out.println("Empty array.");
            // System.exit(0);
            sc.close();
            return;
        } 
        int[] arr = new int[n];
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(LargestNum(arr));

        sc.close();
    }
}