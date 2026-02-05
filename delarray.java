public class delarray {
    public static void main(String[]args){
        int [] arr = { 2, 3, 9, 5, 3, 6};
        int pos=0;
        for (int i =0;i<arr.length;i++){
            if(pos<0 || pos>=arr.length){
                System.out.println("Invalid index");
            }
            else{
                for( i = pos; i<arr.length-1 ;i++){
                    arr[i]=arr[i+1];
                }
                System.out.println("Array after deletion");
                for( i=0; i<arr.length-1; i++){
                    System.out.print(arr[i] + " ");
                }
            }
        }

    }
    
}
