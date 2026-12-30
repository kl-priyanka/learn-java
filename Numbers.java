import java.util.Scanner;

public class Numbers{

    public static void countNumbers(int[] arr){
        int pos = 0, neg = 0, zer = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i]<0){
                neg++;    
            }
            else if(arr[i]>0){
                pos++;
            }
            else{
                zer++;    
            }
        }
        System.out.println("Positive Numbers: "+pos);
        System.out.println("Negative Numbers: "+neg);
        System.out.println("Zeros: "+zer);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        if (n<0){
            System.out.println("Array is not possible to create.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");

        for(int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        countNumbers(arr);
        sc.close();
    }
}