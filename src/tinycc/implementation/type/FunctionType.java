package tinycc.implementation.type;

import java.util.List;

public class FunctionType extends Type {

    
    private Type returnType;

    
    private List<Type> parameterTys;

    // Constructor
    public FunctionType(Type returnType, List<Type> parameterTys) {
        this.returnType = returnType;
        this.parameterTys = parameterTys;
    }

    // we get the return type of the function
    public Type getReturnType() {
        return returnType;
    }

    //we get the list of parameter types for the function
    public List<Type> getParameterTypes() {
        return parameterTys;
    }

    // we change the function type to a string
    @Override
    public String toString() {
        String res = "FunctionType[" + returnType;

        for (Type parameterType : parameterTys) {
            res = res + " , " + parameterType;
        }

        res = res + "]";
        return res;
    }

    @Override
    public boolean complType() {
        
        throw new UnsupportedOperationException("Unimplemented method 'complType'");
    }

    
    @Override
    public Type getTy() {
    
        throw new UnsupportedOperationException("Unimplemented method 'getTy'");
    }
}

    

