package tugas6;

// contoh kelas pewaris Thread
public class ContohThread extends Thread {

    @Override
    public void run() {
        // titik eksekusi thread
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread berjalan: langkah " + i);

            try {
                Thread.sleep(500); // jeda 0.5 detik
            } catch (InterruptedException e) {
                System.out.println("Thread terganggu.");
            }
        }

        System.out.println("Thread selesai dijalankan.");
    }

    public static void runExample() {
        ContohThread t = new ContohThread();
        t.start();  // memulai thread baru
    }
}
