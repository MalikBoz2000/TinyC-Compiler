package tinycc.implementation.statement;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;

public class ExpressionSTM extends Statement{

    
    private Expression expression;
    private Locatable location;

    public ExpressionSTM(Expression expression, Locatable location) {
        this.location=location;
        this.expression = expression;
    }

    public Expression getExpression() {
        return expression;
    }

    public Locatable getLocation() {
        return location;
    }
    
    
    
    @Override
    public String toString() {
        {
            return expression.toString();
        }
    }
    
}
