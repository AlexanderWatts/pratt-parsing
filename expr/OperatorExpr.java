package expr;

import token.Token;

public class OperatorExpr implements Expr {

    public Expr lhs;
    public Token token;
    public Expr rhs;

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
