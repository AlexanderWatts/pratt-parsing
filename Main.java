import expr.Expr;
import expr.OperatorExpr;
import parser.*;

public class Main {

    public static void main(String[] args) {
        Parser parser = new Parser();
        Expr expr = parser.parseExpression(0);
        expr.print();
        System.out.println("");

        if (expr instanceof OperatorExpr) {
            OperatorExpr e = (OperatorExpr) expr;
            System.out.println(e.lhs);
            System.out.println(e.token);
            System.out.println(e.rhs);
        }
    }
}
