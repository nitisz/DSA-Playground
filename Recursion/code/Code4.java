public class Code4 {
    public static void main(String[] args) {
        // fibonacci number - 0, 1, 1, 2, 3, 5, 8, 13
        // Common sense says: f(n) = f(n-1) + f(n-2) -> This is known as recurrence relation
        System.out.println(fibonacci(7));

    }

    static int fibonacci(int n) {
        // Base Condition
        if(n < 2) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
