package parselet;

import expr.Expr;
import parser.Parser;
import token.Token;

public interface PrefixParselet {
    public Expr parse(Parser parser, Token token);
}
