public class SeconLargestNumber{
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 3, 8, 9, 3, 5, 7, 10, 9, 11};
        int largest= arr[0];
        int secondLargest = 0;
        for(int i : arr){
            if(i>largest){
                secondLargest = largest;
                largest = i;
            } else if( i != largest && i>secondLargest){
                secondLargest = i;
            }
        }
        System.out.println(secondLargest);
    }
}