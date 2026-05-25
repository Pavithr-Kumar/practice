public class CheckArrayIsSorted {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 4, 7, 8, 12, 13};
        boolean isSorted = true;
        for(int i =0; i< arr.length-1; i++){
          if(arr[i]>arr[i+1]){
            isSorted = false;
            break;
          }
        }
        System.out.println("Is Sorted "+isSorted);
        System.out.println("Hello");
    }
}
