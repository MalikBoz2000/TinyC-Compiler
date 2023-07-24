package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class ReturnSTM extends Statement{

     private final Locatable location;
    private final Expression exp;

    public ReturnSTM(Locatable location, Expression exp) {
        this.location = location;
        this.exp = exp;
    }

    public Locatable getLoc() {
        return location;
    }

    public Expression getExpression() {
        return exp;
    }

    @Override
    public String toString() {
        if (exp != null) {
            return "Return[" + exp.toString() + "]";
        } else {
            return "Return[]";
        }
    }
}
    

