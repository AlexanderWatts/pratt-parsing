package parselet;

import expr.Expr;
import parser.Parser;
import token.Token;

public interface InfixParselet {
    // Always assumes that the left hand side of an operator has been parsed
    public Expr parse(Parser parser, Expr lhs, Token token);
    int getPrecedence();
}
