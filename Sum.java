import java.util.Scanner;
public class Sum {
    
    public static int calculateSum(int[] arr){
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
            sum += arr[i];
        
        return sum;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        if(n<0){
            System.out.println("Array is not possible to create.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the elemets of the array: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int sum = calculateSum(arr);

        System.out.println("Sum: "+sum);
        sc.close();
    }
}
