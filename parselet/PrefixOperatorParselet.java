package parselet;

import expr.Expr;
import expr.PrefixExpr;
import parser.Parser;
import token.Token;

// foo++
// foo
// lhs = prefixMap.get(foo) -> NameExpr
// in while loop
//     consume first +
//     infixMap.get(+) -> BinaryParselet
//     BinaryParselet.parse(lhs/NameExpr)
//          rhs = parser.parseExpression();
// consume +
// lhs = prefixMap.get(+) -> PrefixParselet
// PrefixParselet.parse()
//     operand = parser.parseExpression();
//
public class PrefixOperatorParselet implements PrefixParselet {

    public int precedence;

    public PrefixOperatorParselet(int precedence) {
        this.precedence = precedence;
    }

    public Expr parse(Parser parser, Token token) {
        Expr operand = parser.parseExpression(precedence);
        return new PrefixExpr(token, operand);
    }
}
