public class NegateExpression implements Expression {
    private final Expression expression;

    public NegateExpression(Expression expression){
        this.expression = expression;
    }

    @Override
    public double calculate() {
        return -(expression.calculate());
    }
}
