public class MinusExpression extends BinaryExpression{

    public MinusExpression(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public double calculate() {
        return left.calculate() - right.calculate();
    }
}
