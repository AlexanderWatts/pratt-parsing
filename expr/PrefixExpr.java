package expr;

import token.Token;

public class PrefixExpr implements Expr {

    private Token token;
    private Expr rhs;

    public PrefixExpr(Token token, Expr rhs) {
        this.token = token;
        this.rhs = rhs;
    }

    public void print() {
        System.out.print(token.toString());
        rhs.print();
    }
}
