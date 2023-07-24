package tinycc.implementation.type;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;
import tinycc.parser.TokenKind;

public class VoidTy extends ObjectTy {


    private TokenKind typename;
    Diagnostic diagnostic;
    Locatable location;

    public VoidTy(TokenKind V)
    {
        if(V != TokenKind.VOID)
        {
            diagnostic.printError(location, "Something wrong");
        }
        this.typename = V;
    }

    public TokenKind getthetypename(){
        return typename;
    }

    

    @Override
    public String toString() {
        return "Type_" +typename;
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
    

