import java.util.Arrays;

public class RotateArrayByKTimes {
    public static void main(String[] args) {
        int[] arr = { 4, 9, 0, 7, 2, 5, 8 };
        int k = 3;
        reverseArray(arr, 0, arr.length - k - 1);
        reverseArray(arr, arr.length - k, arr.length - 1);
        reverseArray(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));

    }

    private static void reverseArray(int[] arr, int start, int end) {
        int temp = 0;
        while (start < end) {
            System.out.println("Start : " + start + " , End : " + end);
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
