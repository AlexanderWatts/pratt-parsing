package expr;

import token.Token;

public class NameExpr implements Expr {

    private Token token;

    public NameExpr(Token token) {
        this.token = token;
    }

    public void print() {
        System.out.print(token.toString());
    }
}
