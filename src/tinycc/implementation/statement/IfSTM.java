package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class IfSTM extends Statement{

     private final Locatable location;
    private final Expression e;
    private final Statement S1;
    private final Statement S2;

    public IfSTM(Locatable location, Expression e, Statement S1, Statement S2) {
        this.location = location;
        this.e = e;
        this.S1 = S1;
        this.S2 = S2;
    }

    public Locatable getLoc() {
        return location;
    }

    public Expression getCondition() {
        return e;
    }

    public Statement getConsequence() {
        return S1;
    }

    public Statement getAlternative() {
        return S2;
    }

    @Override
    public String toString() {
        String res = "If[" + e.toString() + ", " + S1.toString();
        if (S2 != null) {
            res += ", " + S2.toString();
        }
        res += "]";
        return res;
    }
    
}
