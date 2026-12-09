public class Main {
    public static void main(String[] args) {
        NumberExpression number = new NumberExpression(42);
        double val = number.calculate();
        System.out.println(val);

        Expression expression = new MinusExpression(
                new PlusExpression(
                        new NumberExpression(5),
                        new NumberExpression(3)
                ),
                new NumberExpression(2)
        );
        System.out.println(expression.calculate());
    }
}