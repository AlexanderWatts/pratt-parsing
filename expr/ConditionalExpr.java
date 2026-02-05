package expr;

public class ConditionalExpr implements Expr {

    private Expr condition;
    private Expr thenArm;
    private Expr elseArm;

    public ConditionalExpr(Expr condition, Expr thenArm, Expr elseArm) {
        this.condition = condition;
        this.thenArm = thenArm;
        this.elseArm = elseArm;
    }

    public void print() {
        condition.print();
        System.out.print(" ? ");
        thenArm.print();
        System.out.print(" : ");
        elseArm.print();
    }
}
