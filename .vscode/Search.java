import java.util.Scanner;
import java.util.Arrays;

public class Search{

    public static int binarySearch(int[] arr, int target){
        int low = 0, high = arr.length-1, mid = (low+high)/2;
        while(low<=high){
            mid = low + (high-low) / 2;
            if (arr[mid]==target){
                return mid;
            }
            else if(target<arr[mid]){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int n = sc.nextInt();
        if(n<1){
            System.out.println("Array cannot be created.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.println("Enter the element you want to find: ");
        int target = sc.nextInt();

        int result = binarySearch(arr, target);

        if(result==-1){
            System.out.println("Your target doesn't exist.");
            sc.close();
            return;
        }
        else
            System.out.println("Target found at "+result+".");

        sc.close();
    }
}