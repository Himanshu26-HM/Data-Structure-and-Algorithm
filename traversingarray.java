public class traversingarray {
   
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("Enter element to count occurence :");

        int count = 0;
        for(int i = 0; i<5; i++){
            if(arr[i]==count){
                count++;
            }
        }
        System.out.println("Number os occurence of" + " " + count);
    }
}



