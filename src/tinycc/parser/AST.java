package tinycc.parser;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import tinycc.diagnostic.Locatable;
import tinycc.implementation.expression.Expression;
import tinycc.implementation.expression.FunctionCall;
import tinycc.implementation.expression.BinaryExpressions.BinaryExp;
import tinycc.implementation.expression.PrimaryExpression.PrimaryExp;
import tinycc.implementation.expression.PrimaryExpression.PrimaryExp_IDENTIFIER;
import tinycc.implementation.expression.UnaryExpression.UnaryExp;
import tinycc.implementation.statement.BlockSTM;
import tinycc.implementation.statement.DeclarationSTM;
import tinycc.implementation.statement.ExpressionSTM;
import tinycc.implementation.statement.FunctionSTM;
import tinycc.implementation.statement.GlobalVarstatment;
import tinycc.implementation.statement.IfSTM;
import tinycc.implementation.statement.ReturnSTM;
import tinycc.implementation.statement.Statement;
import tinycc.implementation.statement.WhileSTM;
import tinycc.implementation.type.IntType;
import tinycc.implementation.type.FunctionType;
import tinycc.implementation.type.PointerType;
import tinycc.implementation.type.Type;
import tinycc.implementation.type.VoidTy;

public class AST implements ASTFactory{

    @Override
    public Statement createBlockStatement(Locatable loc, List<Statement> statements) {
       return new BlockSTM(loc, statements);
    }

    @Override
    public Statement createDeclarationStatement(Type type, Token name, Expression init) {
        return new  DeclarationSTM(type, name, init);
    }

    @Override
    public Statement createExpressionStatement(Locatable loc, Expression expression) {
        return new ExpressionSTM(expression, loc);
    }

    @Override
    public Statement createIfStatement(Locatable loc, Expression condition, Statement consequence,
            Statement alternative) {
       return new IfSTM(loc, condition, consequence, alternative);
    }

    @Override
    public Statement createReturnStatement(Locatable loc, Expression expression) {
       return new ReturnSTM(loc, expression);
    }

    @Override
    public Statement createWhileStatement(Locatable loc, Expression condition, Statement body) {
       return new WhileSTM(loc, condition, body);
    }

    @Override
    public Type createFunctionType(Type returnType, List<Type> parameters) {
        return new FunctionType(returnType, parameters);
    }

    @Override
    public Type createPointerType(Type pointsTo) {
        return new PointerType(pointsTo);
    }

@Override
public Type createBaseType(TokenKind kind) {
    switch (kind) {
        case INT:
        case CHAR:
            return new IntType(kind);
        case VOID:
            return new VoidTy(kind);
        default:
            throw new IllegalArgumentException("Non-usable type");
    }
}


    @Override
    public Expression createBinaryExpression(Token operator, Expression left, Expression right) {
        return new BinaryExp( right, left,  operator);
            
    }

    @Override
    public Expression createCallExpression(Token token, Expression callee, List<Expression> arguments) {
        return new FunctionCall(callee, arguments, token);
    }

    @Override
    public Expression createConditionalExpression(Token token, Expression condition, Expression consequence,
            Expression alternative) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createConditionalExpression'");
    }

    @Override
    public Expression createUnaryExpression(Token operator, boolean postfix, Expression operand) {
         return new UnaryExp(operator, postfix, operand);
    }

   @Override
public Expression createPrimaryExpression(Token token) {
    TokenKind K = token.getKind();
    switch (K) {
        case IDENTIFIER:
            return new PrimaryExp_IDENTIFIER(token);
        case CHARACTER:
        case NUMBER:
        case STRING:
            return new PrimaryExp(token);
        default:
            throw new IllegalArgumentException("Wrong primary expression: " + K);
    }
}



    private List<Statement> transUnit= new ArrayList<>();
    @Override
    public void createExternalDeclaration(Type type, Token name) {
       GlobalVarstatment globalVariable = new GlobalVarstatment(type, name);
        transUnit.add(globalVariable);
    }

    @Override
    public void createFunctionDefinition(Type type, Token name, List<Token> parameterNames, Statement body) {
       
        FunctionSTM function = new FunctionSTM(type, name, parameterNames, body);
        transUnit.add(function);
        
    }
    
    
   
}

