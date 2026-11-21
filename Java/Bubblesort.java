public class Bubblesort{
     public static void main(String[] args) {
        int arr[]={10,3,6,1,20,4};
        Bubblesort(arr);
        Printarray(arr);
        
     }
     public static void Bubblesort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
     }
     public static void Printarray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.println("The sorted array is" + arr[i]);
        }
     }
    }

