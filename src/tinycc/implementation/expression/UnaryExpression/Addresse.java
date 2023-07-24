package tinycc.implementation.expression.UnaryExpression;

import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.Identifier;
import tinycc.parser.Token;

public class Addresse extends UnaryExp{

    public Addresse(Token operator, boolean postfix, Expression operand) {
        super(operator, postfix, operand);
        
    }

    public boolean isLvalue() {
       return getOperand() instanceof Identifier;
    }
    
}
