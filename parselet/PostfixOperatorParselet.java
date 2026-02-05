package parselet;

import expr.Expr;
import expr.PostfixExpr;
import parser.Parser;
import token.Token;

public class PostfixOperatorParselet implements InfixParselet {

    public int precedence;

    public PostfixOperatorParselet(int precedence) {
        this.precedence = precedence;
    }

    public Expr parse(Parser parser, Expr lhs, Token token) {
        return new PostfixExpr(lhs, token);
    }

    @Override
    public int getPrecedence() {
        return precedence;
    }
}
