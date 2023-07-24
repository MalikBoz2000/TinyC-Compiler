package tinycc.implementation.expression.BinaryExpressions;

import tinycc.diagnostic.Diagnostic;

//import java.util.function.BinaryOperator;

import tinycc.implementation.expression.Expression;
import tinycc.implementation.type.Type;
import tinycc.parser.Token;
//import tinycc.parser.TokenKind;
import tinycc.parser.TokenKind;

public class BinaryExp extends Expression {

   
    Expression lhs, rhs;
    Token operator;

    // Constructor
    public BinaryExp(Expression lhs, Expression rhs, Token operator) {
        this.lhs = lhs;
        this.rhs = rhs;
        this.operator = operator;
    }

    //we make getters for lhs, rhs, and operator
    public Expression getLhs() {
        return lhs;
    }

    public Expression getRhs() {
        return rhs;
    }

    public Token getOperator() {
        return operator;
    }

    // we make string representation of the binary expression
    @Override
    public String toString() {
        return "Binary_" + this.operator.toString() + "[" + this.rhs.toString() + ", " + this.lhs.toString() + "]";
    }

    // we get the type of the binary expression depending on the operator
    @Override
    public Type getType(Diagnostic diagnostic) {
        switch (operator.getKind()) {
            case SLASH:
                return new DivideExpression(lhs, rhs, operator).getType(diagnostic);
            case PLUS:
                return new AddExpression(lhs, rhs, operator).getType(diagnostic);
            case MINUS:
                return new MinusExpression(lhs, rhs, operator).getType(diagnostic);
            case EQUAL_EQUAL:
                return new EqualExpression(lhs, rhs, operator).getType(diagnostic);
            case BANG_EQUAL:
                return new NotEqualExpression(lhs, rhs, operator).getType(diagnostic);
            case GREATER_EQUAL:
                return new GreaterOrEqualExp(lhs, rhs, operator).getType(diagnostic);
            case LESS_EQUAL:
                return new LessOrEqualExp(lhs, rhs, operator).getType(diagnostic);
            case GREATER:
                return new GreaterThanExpression(lhs, rhs, operator).getType(diagnostic);
            case LESS:
                return new LessThanExpression(lhs, rhs, operator).getType(diagnostic);
            case EQUAL:
                return new AssignExp(lhs, rhs, operator).getType(diagnostic);
            case ASTERISK:
                return new MulExpression(lhs, rhs, operator).getType(diagnostic);
            default:
                diagnostic.printError(operator, "Unsupported operator");
                return null;
        }
    }
}


