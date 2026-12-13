public class Code3 {
    public static void main(String[] args) {
        print(1);
    }

    static void print(int n) {

        // Base Condition - Condition where the recursion stops making new call
        if (n == 5) {
            System.out.println(n);
            return;
        }

        System.out.println(n);

        // recursive call
        // if you're calling a function again and again, you can treat it as a separate call in the stack

        // this is call tail recursion
        // this is the last function call
        print(n + 1);
    }
}
