package tugas6;

import java.util.Scanner;

public class MultiThread {

    // kelas thread sederhana
    static class Worker extends Thread {
        int id;

        Worker(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            System.out.println("Thread " + id + " sedang berjalan...");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Thread " + id + " terganggu");
            }
        }
    }

    public static void run() {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread yang ingin dibuat: ");
        int jumlah = in.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            new Worker(i).start(); // membuat banyak thread
        }
    }
}
