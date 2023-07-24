package tinycc.implementation.type;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.parser.TokenKind;

public class IntType extends ScalarTy {

    
    
    
   private TokenKind kind;
    Diagnostic diagnostic;
    Locatable location;

    public IntType(TokenKind token)
    {
        if(token!=TokenKind.INT && token!=TokenKind.CHAR )
        {
            diagnostic.printError(location, "Something wrong");
        }
        this.kind=token;
    }

    public TokenKind getthetypename(){
        return kind;
    }

    

   @Override
public String toString() {
    if (kind == TokenKind.CHAR) {
        return "Type_char";
    } else {
        return "Type_int";
    }
}


    @Override
    public boolean complType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'complType'");
    }

    @Override
    public Type getTy() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTy'");
    }
    
}
