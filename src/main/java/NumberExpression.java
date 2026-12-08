public class NumberExpression implements Expression {

    private int value;

    public NumberExpression(int value) {
        this.value = value;
    }

    @Override
    public double calculate() {
        return value;
    }
}