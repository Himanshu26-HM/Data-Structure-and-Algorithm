import java.util.Scanner;
public class Arrays{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of an array");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter " + n + " element");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Array : ");
        for(int i=0; i<n ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.print("Enter the num :");
        int num = sc.nextInt();
        for(int i=0;i<=num ; i++){
            if(arr[i]==num){
                System.out.println(arr[i]);
            }
        }
    }
}