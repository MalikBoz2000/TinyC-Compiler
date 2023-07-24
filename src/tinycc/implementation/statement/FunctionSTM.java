package tinycc.implementation.statement;

import java.util.List;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class FunctionSTM  extends Statement{

     private Type returnType;
        private Token name;
        private List<Token> parameterNames;
        private Statement body;

        public FunctionSTM(Type returnType, Token name, List<Token> parameterNames, Statement body) {
            this.returnType = returnType;
            this.name = name;
            this.parameterNames = parameterNames;
            this.body = body;
        }

        @Override
        public String toString() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'toString'");
        }

    // @Override
    // public String toString() {
    //     String str = returnType.toString() + " " + name.toString() + "[";
    //     if (parameterNames != null && !parameterNames.isEmpty()) {
    //     int i = 0;
    //     while (i < parameterNames.size()) {
    //         str += parameterNames.get(i).toString();
    //          if (i < parameterNames.size() - 1) {
    //              str += ", ";
    //          }
    //          i++;
    //     }
    // }
    //     str += "] " + body.toString();
    //     return str;
    // }

    }
    

