package tugas5;

public class Segitiga {
    public static void main(String[] args) {
        System.out.println("Half Triangle:");        
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j < 5; j++) System.out.print(" ");
            for (int k = 1; k <= (2*i - 1); k++) System.out.print("*");
            System.out.println();
        }
        System.out.println("\nFull Triangle:");
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j < 5; j++) System.out.print(" ");
            for (int k = 1; k <= (2*i - 1); k++) System.out.print("*");
            System.out.println();
        }
        for (int i = 5; i >= 1; i--) {
            for (int j = 5; j > i; j--) System.out.print(" ");
            for (int k = (2*i -1); k >= 1; k--) System.out.print("*");
            System.out.println();
        }
    }
}
