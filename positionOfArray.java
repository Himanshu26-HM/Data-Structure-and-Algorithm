import java.util.Scanner;
public class positionOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {22,66,48,39,75};
        System.out.print(arr);
        
        System.out.println("Enter the elemnent : ");
        int element = sc.nextInt();

        System.out.println("Enter position (  0" + arr.length + "):");
        int pos = sc.nextInt();

        int [] newarr = new int[arr.length + 1];
        for(int i=0,j=0;  i<newarr.length; i++){
            if (i == pos) {
                newarr[i] = element;
            } else {
                newarr[i] = arr[j];
                j++;
            }
        }
        System.out.println("Array after insertion:");
        for(int i=0; i<newarr.length;i++){
            System.out.print(newarr[i] + " ");
        }

    }
}
