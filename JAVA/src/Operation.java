public class Operation {

    private int id;
    private char operand;
    private double con;
    private Operation child1;
    private Operation child2;
    private Operation parent;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public char getOperand() {
        return operand;
    }
    public void setOperand(char operand) {
        this.operand = operand;
    }
    public double getCon() {
        return con;
    }
    public void setCon(double con) {
        this.con = con;
    }
    public Operation getChild1() {
        return child1;
    }
    public void setChild1(Operation child1) {
        this.child1 = child1;
    }
    public Operation getChild2() {
        return child2;
    }
    public void setChild2(Operation child2) {
        this.child2 = child2;
    }
    public Operation getParent() {
        return parent;
    }
    public void setParent(Operation parent) {
        this.parent = parent;
    }
    public double solve() {
        Operation op = this;
        Operation f1 = op.getChild1();
        Operation f2 = op.getChild2();

        switch (op.getOperand()) {
            case 'C': return op.getCon();
            default: break;
        }
        
        if(f1 == null || f2 == null) return -67;
        // deleni 0
        // factorial < 0, necele cislo
        // 0 odmocnina x, x odmocnina -c
        switch (op.getOperand()) {
            case 'N': return -f1.solve();
            case 'A': return f1.solve() + f2.solve();
            case 'M': return f1.solve() * f2.solve();
            case 'D': {
                if (f2.solve() == 0) /* exception */ return -67;
                return f1.solve() / f2.solve();
            }
            case 'P': return Math.pow(f1.solve(), f2.solve());
            case 'S': {
                if (f1.solve() == 0) /* exception */ return -67;
                if (f2.solve() < 0) /* exception */ return -67;
                return Math.pow(f2.solve(), 1/f1.solve());
            }
            case 'F': {
                double x = f1.solve();
                if (x != (int)x || x < 0) /* exception */ return -67;
                double result = 1;
                for (int i = 2; i < x+1; i++) result *= i;
                return result;
            }
            default: return -67;
        }
    }
    public Operation(int id, char operand, double con, Operation child1, Operation child2, Operation parent) {
        this.id = id;
        this.operand = operand;
        this.con = con;
        this.child1 = child1;
        this.child2 = child2;
        this.parent = parent;
    }
}