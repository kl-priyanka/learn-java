import java.util.Scanner;

public class Linearsearch {
    
    public static int linearSearch(int[] arr, int result){
        for(int i = 0; i<arr.length; i++){
            if(arr[i]==result){
                return i;
            }
        }
        
        return -1;
    }

    public static int countOccurrences(int[] arr, int result){
        int count = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]==result){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n, arr[];
        System.out.println("Enter the array size: ");
        n = sc.nextInt();
        if(n<1) {
            System.out.println("Array cannot be created.");
            sc.close();
            return;
        }
        arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element you want to find: ");
        int result = sc.nextInt();

        int index = linearSearch(arr, result);
        if (index!=-1)
            System.out.println("The element is at: "+index);
        else
            System.out.println("Element not found.");

        int count = countOccurrences(arr, result);
        if(count>1)
            System.out.println("It is repeated "+count+" times.");
        sc.close();
    }
}
