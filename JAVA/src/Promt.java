import java.util.HashMap;

public class Promt {
    private HashMap<Integer, Operation> operations = new HashMap<>();
    private String input;
    private Operation root;
    public String getInput() {
        return input;
    }
    public void setInput(String input) {
        this.input = input;
    }
    public Operation getRoot() {
        return root;
    }
    public void setRoot(Operation root) {
        this.root = root;
    }
    public Promt(String input) {
        this.input = input + ";";
        this.root = null;
    }
    public void generateOperations() {

        while (generateCon());

        generateB('v');
        generateB('^');
        generateB('!');
        generateB('/');
        generateB('*');
        generateB('-');
        input = input.replaceAll("\\(\\+", "(");
        generateB('+');
        while (generateOP());

        root = operations.get(operations.size()-1);
    }
    public void generateB(char operator) {
        String insert = "";
        switch (operator) {
            case '+':
                insert = "A";
                break;
            case '-':
                insert = "N";
                break;
            case '!':
                insert = "";
                break;
            case '*':
                insert = "M";
                break;
            case '/':
                insert = "D";
                break;
            case '^':
                insert = "P";
                break;
            case 'v':
                insert = "S";
                break;
        
            default:
                break;
        }
        
        for (int i = 0; i < input.length(); i++) {

            char c = input.charAt(i);

            if (i > 0 && c == operator) {

                int rightB = -40;
                int leftB = -40;
                int bracketCount = 0;
                
                for (int j = i-1; j > -1; j--) {
                    if (operator == '-') {
                        leftB = i;
                        break;
                    }
                    char cj = input.charAt(j);
                    if (cj == '}' || cj == ')') bracketCount++;
                    if (cj == '{' || cj == '(') bracketCount--;
                    if (bracketCount == 0) {
                        leftB = j;
                        if (j == -1) leftB = j+1;
                        break;
                    }
                }
                bracketCount = 0;
                for (int j = i+1; j < input.length(); j++) {
                    if (operator == '!') {
                        rightB = i+1;
                        break;
                    }

                    char cj = input.charAt(j);
                    if (cj == '}' || cj == ')') bracketCount--;
                    if (cj == '{' || cj == '(') bracketCount++;
                    if (bracketCount == 0) {
                        rightB = j+1;
                        break;
                    } 
                }

                /*if (operator == '-') {
                    rightB++;
                    leftB++;
                }*/
                String F = "";
                if (operator == '!') {
                    rightB--;
                    F = "F";
                }
                String A = "";
                if (operator == '-') A = "+";

                if(leftB > -1 && rightB > -1) {
                    input = input.substring(0, i) + insert + input.substring(i+1, input.length());
                    insertBrackets(leftB, rightB, A + "(" + F, ")");
                    System.out.println(input);
                    i = 0;
                }
            }
        }
    }
    
    public boolean generateCon() {
        int startI;
        int endI= 0;
        for (int i = 0; i < input.length(); i++) {
            char c =  input.charAt(i);
            if (c == '{') {
                i++;
                while (input.charAt(i) != '}') i++;
                continue;
            }

            if (Character.isDigit(c) ) {
                boolean isFloat = false;
                double result = 0;
                startI = i;
                for (int j = i; j < input.length(); j++) {
                    endI = j;
                    char n =  input.charAt(j);
                    if (n == '.' || n == ',') {
                        isFloat = true;
                        i = j;
                        continue;
                    }
                    else if (!Character.isDigit(n)) {
                        break;
                    }
                    result = isFloat ? (n - '0') + result * 10 : (n - '0') + result * 10;
                }

                Operation op = new Operation(operations.size(), 'C', result, null, null, null);
                operations.put(op.getId(), op);
                if (this.root == null) this.root = op;
                insertBrackets(startI, endI, "{", "}", "" + op.getId());
                return true;
            }
        }
        return false;
    }
    
    public boolean generateOP() {
        System.out.println(input);
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '(') {
                char operand = '0';
                for (int j = i+1; j < input.length(); j++) {
                    c = input.charAt(j);
                    if (c != '(' && c != ')' && c != '{' && c != '}' && !Character.isDigit(c)) operand = c;
                    if (c == '(') break;
                    if (c == ')') {
                        makeOP(i, j + 1, operand);
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public void makeOP(int indexS, int indexE, char operand) {
        if (operand == '0') {
            System.out.println(input);
            StringBuilder sb = new StringBuilder(input);
            sb.deleteCharAt(indexE);
            sb.deleteCharAt(indexS);
            input = sb.toString();
            return;
        }
        Operation op1 = getFirstOP(indexS);
        Operation op = new Operation(operations.size(), operand, 0, op1, op1, null);
        operations.put(op.getId(), op);
        
        if (operand == 'F' || operand == 'N') {
            insertBrackets(indexS, indexE, "{", "}", "" + op.getId());
            return;
        }
        
        Operation op2 = getFirstOP(indexS + 2);
        insertBrackets(indexS, indexE, "{", "}", "" + op.getId());
        op.setChild2(op2);
    }

    public Operation getFirstOP(int index) {
        int result = 0;
        for (int i = index; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '{') {
                for (int j = i+1; j < input.length(); j++) {
                    c = input.charAt(j);
                    if(c == '}') return operations.get(result);
                    result = 10 * result + (c - '0');
                }
            }
        }
        return null;
    }

    private void insertBrackets(int start, int end, String startB, String endB) {
        input = input.substring(0, start) + startB + input.substring(start, end) + endB + input.substring(end, input.length());
    }
    private void insertBrackets(int start, int end, String startB, String endB, String text) {

        input = input.substring(0, start) + startB + text + endB + input.substring(end, input.length());
    }

}
