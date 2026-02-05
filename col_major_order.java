import java.util.Scanner;

public class col_major_order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows :");
        int rows = sc.nextInt();
        System.out.print("Enter the cols :");
        int cols = sc.nextInt();
        int [][] arr = new int[rows][cols];

        System.out.print("Enter the elements of array :");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                arr[i][j]= sc.nextInt();
            }
        }
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(arr[j][i] + " ");


            }
        }
        System.out.println();
        
    }
}
