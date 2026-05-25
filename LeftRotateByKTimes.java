import java.util.Arrays;

public class LeftRotateByKTimes {
    public static void main(String[] args) {
        int[] arr = { 2, 5, 9, 1, 3, 0, 4 };
        int k = 3;
        int[] result = new int[arr.length];
        int j = 0;
        for (int i = arr.length - k; i < arr.length; i++, j++) {
            result[j] = arr[i];
        }
        for (int i = 0; i < arr.length - k; i++, j++) {
            result[j] = arr[i];

        }

        System.out.println(Arrays.toString(result));
        int temp = 0;
        while (k != 0) {
            temp = arr[arr.length - 1];
            for (int i = arr.length - 1; i > 0; i--) {
                int swap = arr[i];
                arr[i] = arr[i - 1];
                arr[i - 1] = swap;
            }
            k--;
        }
        System.out.println("After while loop");
        System.out.println(Arrays.toString(arr));
    }

}
