import java.util.Arrays;

public class UnionOfArrays {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 3, 4, 5, 6 };
        int[] arr2 = { 5,5,5,5,5 };
        int i = 0;
        int j = 0;
        int k = 0;
        int[] res = new int[arr1.length + arr2.length];
        while (i < arr1.length && j < arr2.length) {
            if (k >= 1 && arr1[i] == res[k - 1]) {
                i++;
                
                continue;
            } else if (k >= 1 && arr2[j] == res[k - 1]) {
                j++;
                continue;
            }
            if (arr1[i] < arr2[j]) {
                res[k] = arr1[i];
                i++;
                k++;

            } else if (arr1[i] > arr2[j]) {
                res[k] = arr2[j];
                j++;
                k++;
            } else if (arr1[i] == arr2[j]) {
                res[k] = arr2[j];
                i++;
                j++;
                k++;
            }
        }
        while (i < arr1.length) {
            if (k >= 1 && arr1[i] == res[k - 1]) {
                i++;
                continue;
            } else {
                res[k] = arr1[i];
                i++;
                k++;
            }

        }
        while (j < arr2.length) {
            if (k >= 1 && arr2[j] == res[k - 1]) {
                j++;
                continue;
            } else {
                res[k] = arr2[j];
               
                j++;
                k++;
            }
        }
        System.out.println(Arrays.toString(res));
    }
}
