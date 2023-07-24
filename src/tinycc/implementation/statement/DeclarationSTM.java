package tinycc.implementation.statement;

import tinycc.implementation.expression.Expression;
import tinycc.parser.Token;
import tinycc.implementation.type.Type;

public class DeclarationSTM extends Statement {

   private Type type;
    private Token name;
    private Expression init;

    public DeclarationSTM(Type type, Token name, Expression init) {
        this.type = type;
        this.name = name;
        this.init = init;
    }

    public Type getType() {
        return type;
    }

    public Token getName() {
        return name;
    }

    public Expression getInit() {
        return init;
    }

    @Override
    public String toString() {
        if (init != null) {
            return "Declaration_" + name.getText() + " [ " + type.toString() + " , " + init.toString() + " ]";
        } else {
            return "Declaration_" + name.getText() + " [ " + type.toString() + " ]";
        }
    }
    
}
