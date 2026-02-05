package parselet;

import expr.Expr;
import expr.PrefixExpr;
import parser.Parser;
import token.Token;

public class PrefixOperatorParselet implements PrefixParselet {

    public Expr parse(Parser parser, Token token) {
        Expr operand = parser.parseExpression();
        return new PrefixExpr(token, operand);
    }
}
