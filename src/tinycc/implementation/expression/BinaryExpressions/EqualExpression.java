package tinycc.implementation.expression.BinaryExpressions;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.IntType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class EqualExpression extends BinaryExp {

    // we make a constructor
    public EqualExpression(Expression lhs, Expression rhs, Token operator) {
        super(lhs, rhs, operator);
    }

    //we get the type of the equal expression based on the types of lhs and rhs
    @Override
    public Type getType(Diagnostic diagnostic) {
        // we Get the types of the left and right (rhs) expressions
        Type lhsType = getLhs().getType(diagnostic);
        Type rhsType = getRhs().getType(diagnostic);

        //we check if both lhs and rhs are of type "int"
        if (lhsType instanceof IntType && rhsType instanceof IntType) {
            // we return a new IntType that shows the result type of the equal expression
            return new IntType(TokenKind.INT);
        } else if (lhsType instanceof PointerType && rhsType instanceof PointerType && rhsType.complType()) {
            // we check if lhs and rhs are both pointers with compatible types 
            // we return a new IntType representing the result type of the equal expression
            return new IntType(TokenKind.INT);
        } else {
            // If lhs or rhs is not of type "int" or pointer with compatible types, print an error
            diagnostic.printError(operator, "Wrong operand types for equal comparison");
            return null;
        }
    }
}

