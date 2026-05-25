import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        int arr[] = { 1, 1, 1, 2, 2, 2, 3, 3, 4, 5, 5, 6 };
        int i = 0;
        int j = i + 1;
        while (j < arr.length) {
            if (arr[i] == arr[j]) {
                j++;
            } else {
                arr[i + 1] = arr[j];
                i++;
                j++;
            }
        }
        System.out.println("Unique Elemnts :" + (i + 1));
        System.out.println(Arrays.toString(arr));
    }
}
