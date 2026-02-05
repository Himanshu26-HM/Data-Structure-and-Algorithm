import java.util.Scanner;
public class deletearrelement {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int []arr = new int [n];
        System.out.println("Enter the array elements");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();

        }
        System.out.print("Array : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");

        }
        System.out.println("Enter the index position to delete from the given array :");
        int pos = sc.nextInt();

        if(pos<0 || pos>=n){
            System.out.print("Invalid index");
        }
        else {
            for (int i = pos; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
             System.out.println("Array after deletion:");
            for (int i = 0; i < n - 1; i++) {
                System.out.print(arr[i] + " ");
            }
        }


    }
}
