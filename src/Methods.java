public class Methods {
    public static <T> T factorialNumber(int n) {
        if (n == 0) {
            return (T) "Factorial reached base case!";
        } else {
            int factorial = 1;
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }
            return (T) Integer.valueOf(factorial);
        }
    }

    public static void main(String[] args) {

        String result1 = factorialNumber(0);
        System.out.println("n=0 : " + result1);

        Integer result2 = factorialNumber(5);
        System.out.println("n=5 : " + result2);

        Integer result3 = factorialNumber(4);
        System.out.println("n=4 : " + result3);

        int a[] = {1,2,3,4};
        int b[] = {6,7,8,9};
    }
}