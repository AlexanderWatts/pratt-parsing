package parselet;

import expr.Expr;
import expr.NameExpr;
import parser.Parser;
import token.Token;

public class PrefixNameParselet implements PrefixParselet {

    public Expr parse(Parser parser, Token token) {
        return new NameExpr(token);
    }
}
