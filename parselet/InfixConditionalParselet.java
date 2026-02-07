package parselet;

import expr.ConditionalExpr;
import expr.Expr;
import parser.Parser;
import token.Token;
import token.TokenType;

public class InfixConditionalParselet implements InfixParselet {

    public int precedence;

    public InfixConditionalParselet(int precedence) {
        this.precedence = precedence;
    }

    public Expr parse(Parser parser, Expr lhs, Token token) {
        Expr thenArm = parser.parseExpression(precedence);
        // Consume ':' token
        parser.match(TokenType.Colon);
        Expr elseArm = parser.parseExpression(precedence);
        return new ConditionalExpr(lhs, thenArm, elseArm);
    }

    public int getPrecedence() {
        return precedence;
    }
}
