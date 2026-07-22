/** Demonstrates propagation from method1 through method2 to main. */
public class ExceptionPropagationMethods {
    private static void method1() {
        int result = 10 / 0;
        System.out.println(result);
    }

    private static void method2() {
        method1();
    }

    public static void main(String[] args) {
        try {
            method2();
        } catch (ArithmeticException exception) {
            System.out.println("Handled exception in main");
        }
    }
}
