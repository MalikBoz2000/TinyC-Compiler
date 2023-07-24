package tinycc.implementation.expression.UnaryExpression;

import tinycc.parser.Token;
import tinycc.diagnostic.Diagnostic;
//import tinycc.driver.TinyC;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;

public class UnaryExp extends Expression {

   
    private boolean postfix;

    
    private Expression operand;

   
    private Token operator;

    // Constructor
    public UnaryExp(Token operator, boolean postfix, Expression operand) {
        this.operand = operand;
        this.operator = operator;
        this.postfix = postfix;
    }

    // we get the operand expression of the unary expression
    public Expression getOperand() {
        return operand;
    }

    // we Ggt the operator token of the unary expression
    public Token getOperator() {
        return operator;
    }

    // we get the postfix  of the unary expression
    public boolean isPostfix() {
        return postfix;
    }

    // Change the unary expression to a string
    @Override
    public String toString() {
        return "Unary_" + operator + "[" + operand.toString() + "]";
    }

    
    @Override
    public Type getType(Diagnostic diagnostic) {
       
        throw new UnsupportedOperationException("Unimplemented method 'getType'");
    }
}

