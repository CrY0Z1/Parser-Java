public class PlusExpression extends BinaryExpression {

    public PlusExpression(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public double calculate() {
        return left.calculate() + right.calculate();
    }
}
