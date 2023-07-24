package tinycc.implementation.expression.UnaryExpression;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class derefer extends UnaryExp{

    public derefer(Token operator, boolean postfix, Expression operand) {
        super(operator, postfix, operand);
       
    }

    public boolean value(){
        return true;
    }
    
}
