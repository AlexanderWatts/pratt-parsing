import expr.Expr;
import parser.*;

public class Main {

    public static void main(String[] args) {
        Parser parser = new Parser();
        Expr expr = parser.parseExpression();
        expr.print();
    }
}
