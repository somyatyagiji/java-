class factorialJi {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(factorial(n));
    }

    private static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}