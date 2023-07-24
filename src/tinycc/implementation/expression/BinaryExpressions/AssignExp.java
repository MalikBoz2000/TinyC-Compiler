package tinycc.implementation.expression.BinaryExpressions;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;

public class AssignExp extends BinaryExp {

    public AssignExp(Expression lhs, Expression rhs, Token operator) {
        super(lhs, rhs, operator);
       
    }
    
}
