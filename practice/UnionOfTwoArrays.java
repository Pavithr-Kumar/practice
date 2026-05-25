import java.util.Arrays;

class UnionOfTwoArrays {
    public static void main(String[] args) {
        int n = 10, m = 7;
        int arr1[] = { 1, 2, 3, 4, 5,5, 6, 7, 8, 9, 10 }, arr2[] = { 2, 3, 4, 4, 5, 11, 12 };
        int maxSize = m + n;
        int[] res = new int[maxSize];
        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (arr1[i] < arr2[j]) {
                if (res[k] == arr1[i]) {
                    i++;
                }
                res[k] = arr1[i];
                k++;
                i++;
            } else if (arr1[i] > arr2[j]) {
                if (res[k] == arr2[j]) {
                    j++;
                }
                res[k] = arr2[j];
                k++;
                j++;
            } else if (arr1[i] == arr2[j]) {
                res[k] = arr2[j];
                k++;
                j++;
                i++;
            }
        }
        System.out.println(Arrays.toString(res));
        while (i < n && k < maxSize) {
            res[k] = arr1[i];
            k++;
            i++;
        }
        System.out.println(Arrays.toString(res));
        while (j < m && k < maxSize) {
            System.out.println(j + " " + m);

            res[k] = arr2[j];
            k++;
            j++;
        }

        System.out.println(Arrays.toString(res));

    }
}