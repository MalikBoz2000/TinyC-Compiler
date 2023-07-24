package tinycc.implementation.expression.BinaryExpressions;

import tinycc.diagnostic.Diagnostic;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.IntType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;

public class LessThanExpression extends BinaryExp {

    // Constructor
    public LessThanExpression(Expression lhs, Expression rhs, Token operator) {
        super(lhs, rhs, operator);
    }

    // we get the type of the less than expression based on the types of lhs and rhs
    @Override
    public Type getType(Diagnostic diagnostic) {
        // we get the types of the left (lhs) and right (rhs) expressions
        Type lhsType = getLhs().getType(diagnostic);
        Type rhsType = getRhs().getType(diagnostic);

        // we check if both lhs and rhs are of type "int"
        if (lhsType instanceof IntType && rhsType instanceof IntType) {
            // we return a new IntType representing the result type of the less than expression
            return new IntType(TokenKind.INT);
        } else if (lhsType instanceof PointerType && rhsType instanceof PointerType && lhsType.getTy() == rhsType.getTy()) {
            // we check if lhs and rhs are both pointers with the same element type (for pointer comparison)
            // we return a new IntType representing the result type of the less than expression
            return new IntType(TokenKind.INT);
        } else {
            // If lhs or rhs is not of type "int" or pointers with the same element type, print an error
            diagnostic.printError(operator, "Unsupported operand types for less than comparison");
            return null;
        }
    }
}

