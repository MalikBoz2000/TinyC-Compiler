package tinycc.implementation.expression.PrimaryExpression;

import tinycc.parser.Token;
import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;

public class PrimaryExp extends Expression {

    
    private Token type;

    // Constructor
    public PrimaryExp(Token type) {
        this.type = type;
    }

    // we get the type token of the primary expression
    public Token getType() {
        return type;
    }

    // change the primary expression to a string
    @Override
    public String toString() {
        return "Const_" + type.toString();
    }

    
    @Override
    public Type getType(Diagnostic diagnostic) {
        
        throw new UnsupportedOperationException("Unimplemented method 'getType'");
    }

}

    
    
    
    
    

