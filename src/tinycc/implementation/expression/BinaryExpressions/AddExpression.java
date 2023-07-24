package tinycc.implementation.expression.BinaryExpressions;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;

//import java.util.function.BinaryOperator;

import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.PrimaryExpression.IntegerConstant;
import tinycc.implementation.type.IntType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
import tinycc.parser.TokenKind;


public class AddExpression extends BinaryExp {

    public AddExpression(Expression lhs, Expression rhs, Token operator) {
        super(lhs, rhs, operator);
    }

    @Override
    public Type getType(Diagnostic diagnostic) {
        // we get the types of the left (lhs) and right (rhs) expressions
        Type lhsType = getLhs().getType(diagnostic);
        Type rhsType = getRhs().getType(diagnostic);

        //we check if both lhs and rhs are of type "int"
        if (lhsType instanceof IntType && rhsType instanceof IntType) {
            // we return a new IntType that shows the result type of the addition
            return new IntType(TokenKind.INT);
        } 
        //we check if lhs is a pointer type and rhs is of type "int" 
        else if (lhsType instanceof PointerType && lhsType.complType() && rhsType instanceof IntType) {
            // we return a new PointerType with the same element type as lhs
            return new PointerType(lhsType);
        }  // we check if lhs is of type "int" and rhs is a pointer type 
        else if (lhsType instanceof IntType && rhsType instanceof PointerType && rhsType.complType()) {
            
            // we return a new PointerType with the same element type as rhs
            return new PointerType(rhsType);
        } else {
            // If none of the above conditions are true, we throw an error 
            diagnostic.printError(operator, "Unsupported operand types for addition");
            return null;
        }
    }
}

