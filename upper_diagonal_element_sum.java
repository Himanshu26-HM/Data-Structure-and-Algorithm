import java.util.Scanner;

public class upper_diagonal_element_sum {
    
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows :");
        int rows = sc.nextInt();
        System.out.print("Enter the cols :");
        int cols = sc.nextInt();
        int [][] arr = new int[rows][cols];
        int sum=0;

        System.out.print("Enter the elements of array :");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]= sc.nextInt();
                System.out.println(arr[i][j] + " ");
                if(i<j){
                    sum+=arr[i][j];
                }
            }
        }
        System.out.print("Sum of upper diagonal elements is: " + sum);
        System.out.println();
    }
}
