public class SingleNumber1 {
    public static void main(String[] args) {
        //Find the number that appears once, and the other numbers twice
     int[] arr = {1, 2, 2, 4, 3,3,5, 1, 4};
     int result = arr[0];

     for(int i=1;i<arr.length;i++){
        result = result ^ arr[i];
        System.out.println("hello");
     }
     System.out.println("Result = "+result);

    }
    
}
