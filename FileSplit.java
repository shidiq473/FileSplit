import java.io.*;
import java.util.*;

public class FileSplit {

    // Queue untuk menyimpan potongan file
    private Queue<String> queue = new LinkedList<>();

    // Membaca file teks
    public String readTextFile(String path) {
        StringBuilder content = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file! Pastikan file berupa teks biasa.");
        }

        return content.toString();
    }

    // Memotong teks berdasarkan ukuran karakter tertentu
    public void splitToQueue(String text, int partSize) {
        queue.clear(); // bersihkan queue sebelum memotong

        int start = 0;

        while (start < text.length()) {
            int end = Math.min(start + partSize, text.length());
            queue.add(text.substring(start, end));
            start = end;
        }
    }

    // Menampilkan semua potongan yang ada di Queue
    public void showQueue() {
        System.out.println("\n=== HASIL PEMOTONGAN ===");

        int index = 1;
        for (String part : queue) {
            System.out.println("\n[Bagian " + index + "]");
            System.out.println(part);
            index++;
        }
    }

    // MAIN
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileSplit splitter = new FileSplit();

        System.out.print("Masukkan path file teks (.txt): ");
        String path = scanner.nextLine();

        System.out.println("\nMembaca file...");
        String text = splitter.readTextFile(path);

        if (text.isEmpty()) {
            System.out.println("File kosong atau gagal dibaca!");
            return;
        }

        System.out.print("Masukkan jumlah karakter per potongan: ");
        int size = scanner.nextInt();

        splitter.splitToQueue(text, size);
        splitter.showQueue();
    }
}
