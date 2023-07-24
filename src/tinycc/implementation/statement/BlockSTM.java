package tinycc.implementation.statement;

import java.util.List;

import tinycc.diagnostic.Locatable;


public class BlockSTM extends Statement {

    private List<Statement> STM;
    private Locatable location;


    public BlockSTM(Locatable location, List<Statement> STM) {
        this.location = location;
        this.STM = STM;
    }

    //we returns the list of statements in the block.
    public List<Statement> getSTM() {
        return STM;
    }

    ///we returns the location of the block.
    public Locatable getLocation() {
        return location;
    }

    // we returns a string representation of the block and the statements it contains.
     @Override
    public String toString() {
        String res = "Block [ ";
        int t = 0;
        while (t < STM.size()) {
            res = res + STM.get(t).toString();
            if (t < STM.size() - 1) {
                res = res + " , ";
            }
            t++;
        }

        res = res + " ]";
        return res;
    }
}

