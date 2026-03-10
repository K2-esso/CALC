
public class App {
    public static void main(String[] args) throws Exception {
        String input = "6-7";

        Promt p = new Promt(input);
        p.generateOperations();
        System.out.println(p.getRoot().solve());
    }
}
