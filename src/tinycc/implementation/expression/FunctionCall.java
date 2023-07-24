package tinycc.implementation.expression;

import java.util.List;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.type.Type;
//import tinycc.implementation.expression.PrimaryExpression.PrimaryExp;
//import tinycc.implementation.expression.PrimaryExpression.PrimaryExp;
import tinycc.parser.Token;

public class FunctionCall extends Expression {

    
    private Expression callee;

   
    private List<Expression> arg;

    
    private Token token;

    // Constructor
    public FunctionCall(Expression callee, List<Expression> arg, Token token) {
        this.callee = callee;
        this.arg = arg;
        this.token = token;
    }

    // we get the expression representing the function being called
    public Expression getCallee() {
        return callee;
    }

    // we get the list of argument expressions for the function call
    public List<Expression> getArguments() {
        return arg;
    }

    //we get the token representing the function call
    public Token getToken() {
        return token;
    }

    //change  the function call expression to a string
    @Override
    public String toString() {
        String res = "Call[" + callee.toString();
        if (!arg.isEmpty()) {
            res = res + ", ";
            int t = 0;
            while (t < arg.size()) {
                res = res + arg.get(t).toString();
                if (t < arg.size() - 1) {
                    res = res + ", ";
                }
                t++;
            }
        }
        res = res + "]";
        return res;
    }

    
    @Override
    public Type getType(Diagnostic diagnostic) {
       
        throw new UnsupportedOperationException("Unimplemented method 'getType'");
    }
}


