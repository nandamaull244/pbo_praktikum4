package tugas6;

public class TampilArray {

    public static void main(String[]args) {

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Perulangan for biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.print(age[i] + " ");
        }

        System.out.println("\n\nPerulangan foreach");
        for (int x : age) {
            System.out.print(x + " ");
        }

        System.out.println();
    }
}
