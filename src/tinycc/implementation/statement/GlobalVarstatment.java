package tinycc.implementation.statement;

import tinycc.implementation.type.Type;
import tinycc.parser.Token;

public class GlobalVarstatment extends Statement {
     private Type type;
        private Token name;

        public GlobalVarstatment(Type type, Token name) {
            this.type = type;
            this.name = name;
        }

        @Override
        public String toString() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'toString'");
        }

        
    }

