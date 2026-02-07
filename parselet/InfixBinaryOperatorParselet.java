package parselet;

import expr.Expr;
import expr.OperatorExpr;
import parser.Parser;
import token.Token;

public class InfixBinaryOperatorParselet implements InfixParselet {

    public int precedence;

    public InfixBinaryOperatorParselet(int precedence) {
        this.precedence = precedence;
    }

    public Expr parse(Parser parser, Expr lhs, Token token) {
        Expr rhs = parser.parseExpression(precedence);
        return new OperatorExpr(lhs, token, rhs);
    }

    public int getPrecedence() {
        return precedence;
    }
}
