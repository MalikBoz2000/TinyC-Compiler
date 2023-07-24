package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class WhileSTM extends Statement{

   private final Locatable location;
    private final Expression S;
    private final Statement Body;

    public WhileSTM(Locatable location, Expression S, Statement Body) {
        this.location = location;
        this.S = S;
        this.Body = Body;
    }

    public Locatable getLoc() {
        return location;
    }

    public Expression getCondition() {
        return S;
    }

    public Statement getBody() {
        return Body;
    }

    @Override
    public String toString() {
        return "While[" + S.toString() + ", " + Body.toString() + "]";
    }
}
    

