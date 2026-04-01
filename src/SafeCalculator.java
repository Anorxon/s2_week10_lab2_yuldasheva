public class SafeCalculator {//problem 1
    public void calculate(String s1, String s2) {
        try {
            int num1 = Integer.parseInt(s1);
            int num2 = Integer.parseInt(s2);

            int result = num1 / num2;
            System.out.println("Result: " + num1 + " / " + num2 + " = " + result);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integers only.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero. Try again.");
        }
    }
}
