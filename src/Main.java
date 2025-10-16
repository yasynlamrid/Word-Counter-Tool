import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Counter counter = new Counter();
        String path = "resources" + File.separator + "article.txt";// Replace with your file path if needed
        counter.count(path);
        counter.printCount();
    }
}