public class Declaration {
    private String name;
    private Type type;
    private Expression initialization;

    public Declaration(String name, Type type, Expression initialization) {
        this.name = name;
        this.type = type;
        this.initialization = initialization;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    public Expression getInitialization() {
        return initialization;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Declaration_").append(name).append("[").append(type);
        if (initialization != null) {
            sb.append(", ").append(initialization);
        }
        sb.append("]");
        return sb.toString();
    }
}