public class MaximumConsecutiveOnes {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0 };
        int maxCount = 0;
        int tempCount = 0;
        for (int i : arr) {
            if (i == 1) {
                tempCount = tempCount + 1;

            } else {
                if (tempCount > maxCount) {
                    maxCount = tempCount;
                }
                tempCount = 0;
            }
        }

        System.out.println("Count = " + maxCount);
    }
}
