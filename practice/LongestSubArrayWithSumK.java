public class LongestSubArrayWithSumK {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 3, 7, 2, 3, 5, 4, 1, 9, 15 };
        int i = 0, j = 0;
        int target = 15;
        int maxLength = 0;
        int sum = 0;
        while (i != arr.length - 1 && j != arr.length - 1) {
            System.out.println("i = " + i + " j = " + j);
            System.out.println("Sum = " + sum);
            if (i == j) {
                sum = arr[i];
                if (sum == target) {
                    maxLength = maxLength > 1 ? maxLength : 1;
                    i++;
                    j++;
                } else {
                    j++;
                }
            } else if (sum < target) {
                j++;
                sum = sum + arr[j];
                if (sum == target) {
                    maxLength = maxLength > j - i ? maxLength : j - i;
                }
            } else if (sum > target) {
                i++;
                sum = sum - arr[i - 1];
                if (sum == target) {
                    maxLength = maxLength > j - i ? maxLength : j - i;
                }
            } else if (sum == target && j < arr.length - 1) {
                j++;
            }
            System.out.println(maxLength);
        }
        System.out.println("Max Length = " + maxLength);
    }

}
