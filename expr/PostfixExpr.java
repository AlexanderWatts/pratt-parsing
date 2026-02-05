package expr;

import token.Token;

public class PostfixExpr implements Expr {

    private Expr lhs;
    private Token token;

    public PostfixExpr(Expr lhs, Token token) {
        this.lhs = lhs;
        this.token = token;
    }

    public void print() {
        lhs.print();
        System.out.print(token.toString());
    }
}
