import java.util.Scanner;

public class Sort{

    public static void bubbleSort(int[] arr){
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }

    public static void exchange(int[] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=i+1;i<arr.length;j++){
                if(j<arr.length){
                    if(arr[i]>arr[j]){
                        int temp = arr[i];
                        arr[i]=arr[j];
                        arr[j]=temp;
                    }
                }
                else{
                    break;
                }
            }
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        if(n<1){
            System.out.println("Array cannot be created.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        //exchange(arr);
        bubbleSort(arr);
        System.out.println("The sorted array is: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
// 0 1 2 3 4
// 5 2 8 1 3
// 1 5 8 2 3
// 1 2 8 5 3
// 1 2 3 8 5
// 1 2 3 5 8

// 0 1 2 3 4
// 5 2 8 1 3
// 2 5 8