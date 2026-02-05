import java.util.*;
public class row_major_order {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows :");
        int rows = sc.nextInt();
        System.out.print("Enter the cols :");
        int cols = sc.nextInt();
        int [][] arr = new int[rows][cols];

        System.out.print("Enter the elements of array :");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                arr[j][i]= sc.nextInt();
                System.out.print(arr[j][i] + " ");
            }
        }
        System.out.println();

    }
}
