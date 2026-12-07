public class Selectionsort{
     public static void main(String[] args) {
        int arr[]={10,3,6,1,20,4};
        Selectionsort(arr);
        Printarray(arr);
        
     }
     public static void Selectionsort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j<arr.length-i-1; j++){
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

