public class NumberThatAppearsOnce {
    public static void main(String[] args) {
        int[] arr = { 4, 1, 2, 1, 2 };
        int result = 0;
        for (int val : arr) {
            result = result ^ val;
        }
        System.out.println(result);
    }

}
