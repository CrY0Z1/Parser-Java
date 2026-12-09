public class Parser {
    private String input;
    private int position;

    public Expression parse(String input) {
        this.input = input;
        position = 0;
        return parseExpression();
    }

    private Expression parseExpression() {
        skipWhiteSpace();

        Expression expressionLeft = parseTerm();

        while (true) {
            skipWhiteSpace();

            if (position >= input.length()) {
                break;
            }

            if (input.charAt(position) == '+') {
                position++;
                Expression expressionRight = parseTerm();
                expressionLeft = new PlusExpression(expressionLeft, expressionRight);
            } else if (input.charAt(position) == '-') {
                position++;
                Expression expressionRight = parseTerm();
                expressionLeft = new MinusExpression(expressionLeft, expressionRight);
            } else {
                break;
            }
        }
        return expressionLeft;
    }

    private Expression parseTerm() {
        skipWhiteSpace();

        Expression expressionLeft = parseUnary();

        while (true) {
            skipWhiteSpace();

            if (position >= input.length()) {
                break;
            }

            if (input.charAt(position) == '*') {
                position++;
                Expression expressionRight = parseUnary();
                expressionLeft = new MultiplyExpression(expressionLeft, expressionRight);
            } else if (input.charAt(position) == '/') {
                position++;
                Expression expressionRight = parseUnary();
                expressionLeft = new DivideExpression(expressionLeft, expressionRight);
            } else {
                break;
            }
        }
        return expressionLeft;
    }

    private Expression parseUnary() {
        skipWhiteSpace();
        if (position < input.length() && input.charAt(position) == '-') {
            position++;
            return new NegateExpression(parseUnary());
        } else
            return parsePrimary();
    }

    private Expression parsePrimary() {
        skipWhiteSpace();

        if (position < input.length() && input.charAt(position) == '(') {
            position++;
            Expression expression = parseExpression();
            skipWhiteSpace();
            if (position < input.length() && input.charAt(position) == ')') {
                position++;
                return expression;
            } else {
                throw new IllegalArgumentException("Ожидается ')'");
            }
        }

        int number = 0;
        int startPosition = position;

        while (position < input.length() &&
                Character.isDigit(input.charAt(position))) {

            char now = input.charAt(position);
            number = number * 10 + Character.getNumericValue(now);
            position++;
        }

        if (position == startPosition) {
            throw new IllegalArgumentException("Ожидалось число");
        }

        return new NumberExpression(number);
    }

    private void skipWhiteSpace() {
        while (position < input.length()
                && Character.isWhitespace(input.charAt(position))) {
            position++;
        }
    }
}
