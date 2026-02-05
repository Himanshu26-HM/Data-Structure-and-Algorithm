import java.util.Scanner;

public class occurenceelement {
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
        System.out.println("Enter element to count occurence :");
        int yo = sc.nextInt();

        int count = 0;
        for(int i = 0; i<5; i++){
            if(arr[i]==yo){
                count++;
            }
        }
        System.out.println("Number os occurence of" + yo + " " + count);

    }
}
