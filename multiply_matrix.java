import java.util.*;
public class multiply_matrix {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the number of rows for first matrix :");
        int rows = sc.nextInt();
        System.out.print("Enter the number of cols for first matrix :");
        int cols = sc.nextInt();
        int [][] arr = new int [rows][cols];

        int [][] a = new int [rows][cols];
        int [][] b = new int [rows][cols];
        int [][] c = new int [rows][cols];

         System.out.print("Enter the elements of first matrix :");
        for(int i=0; i<rows;i++){
            for(int j=0; j<cols ; j++){
                a[i][j] = sc.nextInt();
            }
        }
         System.out.print("Enter the number of rows for second matrix :");
        int row = sc.nextInt();
        System.out.print("Enter the number of cols for second matrix :");
        int col = sc.nextInt();
        System.out.print("Enter the elements of second matrix :");
        for(int i=0; i<rows;i++){
            for(int j=0; j<cols ; j++){
                b[i][j] = sc.nextInt();
            }
        }
        if()
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                c[i][j]=0;
                for(int k=0;k<cols;k++){
                    c[i][j]+=a[i][j]*b[i][j];
                }
            }
        }
        for(int i=0; i<rows;i++){
            for(int j=0; j<cols ; j++){
                System.out.print(c[i][j]+ " ");
            }
            System.out.println();
        }
    }

    
}
