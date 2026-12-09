public class Parser {
    private String input;
    private int position;

    public Expression parse(String input) {
        this.input = input;
        position = 0;
        return parseExpression();
    }

    private Expression parseExpression() {
        //return parseTerm();
        return  parsePrimary();
    }

    private Expression parseTerm() {
        return null;
    }

    private Expression parseUnary() {
        return null;
    }

    private Expression parsePrimary() {
        int number = 0;

        while (position < input.length() &&
                Character.isDigit(input.charAt(position))) {

            char now = input.charAt(position);
            number = number * 10 + Character.getNumericValue(now);
            position++;
        }

        return new NumberExpression(number);
    }

    private void skipWhitespace() {
        while (position < input.length()
                && Character.isWhitespace(input.charAt(position))) {
            position++;
        }
    }
}
