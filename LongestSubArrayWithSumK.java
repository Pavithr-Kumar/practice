public class LongestSubArrayWithSumK {
    public static void main(String[] args) {
        // Given an array nums of size n and an integer k, find the length of the
        // longest sub-array that sums to k. If no such sub-array exists, return 0.
        int[] arr = { 10, 5, 2, 7, 1, 9 };
        int k = 15;
        int result = 0;
        int i = 0, j = 1;
        int sum = arr[0];
        while (i < j) {
            sum = sum + arr[j];
            System.out.println("Sum = "+sum);
            if (sum == 15) {
                result = result > (j - i + 1) ? result : (j - i + 1);
               i=j;
               j=j+1;
                sum=arr[i];
                continue;
            }
            if (j < arr.length - 1) {
                j++;
            } else {
                sum = sum - arr[i];
                i++;
            }

        }
        System.out.println("Result = " + result);
    }
}
