import java.util.Scanner;
public class array_binary_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {12,15,20,29,34,39,46,50,85};
        System.out.print("Enter the element to search :");
        int target = sc.nextInt();

        int low =0;
        int high = arr.length-1;
        int mid;
        boolean found = false;
        while(low<=high){
            mid = (low+high)/2;
            if(arr[mid]==target){
                System.out.println("Element found ! at index :"+ mid);
                found = true;
                break;
            }
            else if (target < arr[mid]){
                high = mid-1;
            }
            else{
                low = mid + 1;
            }

        }
        if(!found){
            System.out.println("Element not found");
        }
        
    }
}
