import java.util.Scanner;

public class oddneven {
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
            System.out.println(arr[i] + " ");
            if(arr[i]%2==0){
                System.out.println("Even elements are : " + arr[i]);}
                else{
                    System.out.println("Odd elements are :" + arr[i]);
            }

        }
    }

}
