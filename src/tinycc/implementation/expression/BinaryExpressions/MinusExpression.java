package tinycc.implementation.expression.BinaryExpressions;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.IntType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class MinusExpression extends BinaryExp {

    // Constructor
    public MinusExpression(Expression lhs, Expression rhs, Token operator) {
        super(lhs, rhs, operator);
    }

    //we get the type of the minus expression based on the types of lhs and rhs
    @Override
    public Type getType(Diagnostic diagnostic) {
        // we get the types of the left-hand side (lhs) and right-hand side (rhs) expressions
        Type lhsType = getLhs().getType(diagnostic);
        Type rhsType = getRhs().getType(diagnostic);

        // we check if both lhs and rhs are of type "int"
        if (lhsType instanceof IntType && rhsType instanceof IntType) {
            // we return a new IntType representing the result type of the minus expression
            return new IntType(TokenKind.INT);
        } else if (lhsType instanceof PointerType && lhsType.complType() && rhsType instanceof IntType) {
            
            return new PointerType(lhsType);
        } else if (lhsType instanceof PointerType && rhsType instanceof PointerType && rhsType.complType()) {
            
            return new IntType(TokenKind.INT);
        } else {
            // If lhs or rhs is not of type "int" or pointer with compatible types, print an error
            diagnostic.printError(operator, "Unsupported operand types for minus");
            return null;
        }
    }
}


