public class Main {
    public static void main(String[] args) {
        NumberExpression number = new NumberExpression(42);
        double val = number.calculate();
        System.out.println(val);
    }
}