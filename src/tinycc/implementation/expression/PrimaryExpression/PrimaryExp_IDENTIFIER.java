package tinycc.implementation.expression.PrimaryExpression;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;


public class PrimaryExp_IDENTIFIER extends Expression {

    // Token representing the type of the identifier
    private Token type;

    // Constructor
    public PrimaryExp_IDENTIFIER(Token type) {
        this.type = type;
    }

    // we get the type token of the identifier
    public Token getType() {
        return type;
    }

    //change  to a string
    @Override
    public String toString() {
        return "Var_" + type.toString();
    }

    @Override
    public Type getType(Diagnostic diagnostic) {
      
        throw new UnsupportedOperationException("Unimplemented method 'getType'");
    }

}

