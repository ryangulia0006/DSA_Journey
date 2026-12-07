public class CountEvenOdd {

    public static void main(String[] args) {

        int arr[] = {10, 15, 22, 33, 40};

        int evenCount = 0;
        int oddCount = 0;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even Numbers: " + evenCount);
        System.out.println("Odd Numbers: " + oddCount);
    }
}
