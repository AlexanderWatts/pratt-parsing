package expr;

import token.Token;

public class OperatorExpr implements Expr {

    private Expr lhs;
    private Token token;
    private Expr rhs;

    public OperatorExpr(Expr lhs, Token token, Expr rhs) {
        this.lhs = lhs;
        this.token = token;
        this.rhs = rhs;
    }

    public void print() {
        lhs.print();
        System.out.print(token.toString());
        rhs.print();
    }
}
