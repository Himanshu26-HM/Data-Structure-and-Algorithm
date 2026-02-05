// give an array count no elements which are greater than itself,no of element 
// having at least 1 element greater then itself
class greaterthen{
    public static void main(String[] args){
        int max=0;
        int count=0;
        int arr[]={-1,2,5,3,4,5};
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)
                max=arr[i];
        }
       for(int i=0;i<arr.length;i++){
        if (arr[i]!=max){
            count+=1;
        }
        
       }
       System.out.print(count);
    
    }
}
//Psudocode
// Itrate and find max value
//Itrate and get the no of element which are not equal to max.
