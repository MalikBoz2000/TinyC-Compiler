package tinycc.implementation.expression.UnaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.CharacterConstant;
import tinycc.implementation.expression.PrimaryExpression.IntegerConstant;
import tinycc.implementation.expression.PrimaryExpression.StrungL;
import tinycc.parser.Token;

public class Size extends UnaryExp{
      Diagnostic diagnostic;
      Locatable location;
    public Size(Token operator, boolean postfix, Expression operand) {
        super(operator, postfix, operand);
        
    }
      
}

