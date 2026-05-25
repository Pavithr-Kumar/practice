import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        int[] arr = { 1,1, 2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5 };
        int temp=0;
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>arr[j]){
               temp=arr[j+1];
               arr[j+1]=arr[i];
               arr[i]=temp;
               j++;
            }
        }
       System.out.println(Arrays.toString(arr));
    }
}
