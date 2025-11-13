package tugas5;

public class DifferentWhile {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("i++:");
        while (i < 5) {
            System.out.println(i++);
        }
        i = 0;
        System.out.println("++i:");
        while (i < 5) {
            System.out.println(++i);
        }
    }
}
