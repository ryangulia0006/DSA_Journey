public class CountPositiveNegative {

    public static void main(String[] args) {

        int arr[] = {10, -5, 20, -8, 7, -1};

        int positive = 0;
        int negative = 0;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] >= 0) {
                positive++;
            } else {
                negative++;
            }
        }

        System.out.println("Positive Numbers: " + positive);
        System.out.println("Negative Numbers: " + negative);
    }
}
