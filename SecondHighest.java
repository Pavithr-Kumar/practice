class SecondHighest {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 6, 7, 3, 9, 5, 9, 3 };
        int max = arr[0];
        int secMax = -1;
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                secMax = max;
                max = arr[i];
            }
        }
        System.out.println("Second Max : " + secMax);
    }
}