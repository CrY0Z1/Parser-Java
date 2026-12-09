public abstract class BinaryExpression implements Expression {
    protected Expression left;
    protected Expression right;

    protected BinaryExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public abstract double calculate();
}
