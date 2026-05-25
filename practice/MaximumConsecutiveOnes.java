public class MaximumConsecutiveOnes {
    public static void main(String[] args) {
        int[] prices = { 1, 1,1,1,1, 0, 1, 1, 0, 1, 0, 1, 1, 1,1,0 };
        int max = 0;
        int count = 0;
        for (int val : prices) {
            if (val == 1) {
                count++;
            }
            max = count > max ? count : max;
            if (val == 0) {
                count = 0;
            }
        }
        System.out.println("Max ones = " + max);
    }
}
