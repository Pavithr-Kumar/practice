public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,5};
        int n = arr.length;
        int sum = (n * (n+1))/2;
        int res=0;
        for(int i=0;i<arr.length;i++){
            res=res+ arr[i];
        }

        System.out.println(sum-res);
    }
}
