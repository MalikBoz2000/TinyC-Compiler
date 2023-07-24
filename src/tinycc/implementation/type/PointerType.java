package tinycc.implementation.type;

import tinycc.diagnostic.Diagnostic;
import tinycc.diagnostic.Locatable;

public class PointerType extends ScalarTy{

    private Type typebase;
    private Locatable location;
    Diagnostic diagnostic;

    public PointerType(Type chickennuggets)
    {   
        if(chickennuggets instanceof FunctionType)
        {
            diagnostic.printError(location, "Something wrong");
        }
        this.typebase=chickennuggets;
    }

    public Type gettypeBasType(){
        return typebase;
      }

    @Override
    public String toString() {
        return "Pointer[" + typebase.toString()+"]";
    }

    
    

    @Override
    public boolean complType() {
         if (typebase instanceof ScalarTy)
        {
            return true;
        }
        return false;
    }
    @Override
    public Type getTy(){
        return typebase;
      }
    
}
