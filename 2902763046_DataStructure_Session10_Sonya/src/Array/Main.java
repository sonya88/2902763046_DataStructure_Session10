package Array;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== WAKTU OPERASI ARRAY ===");
        
        int N = 1000;
        // Kita beri kapasitas ekstra (+5) agar aman saat disisipkan data baru
        int[] arr = new int[N + 5]; 
        
        // Mengisi array dengan data berurutan (bilangan genap)
        // Ini sekaligus setup agar Binary Search bisa jalan dengan valid
        for (int i = 0; i < N; i++) {
            arr[i] = i * 2;
        }
        int currentSize = N;

        // 1. Cek Waktu Traversal
        long start = System.nanoTime();
        System.out.print("Melakukan Traversal... ");
        ArrayOperations.traverse(arr, currentSize);
        long end = System.nanoTime();
        double traversalTime = (end - start) / 1_000_000.0;

        // 2. Cek Waktu Linear Search (Mencari elemen di paling ujung/terburuk)
        int targetLinear = (N - 1) * 2; 
        start = System.nanoTime();
        ArrayOperations.linearSearch(arr, currentSize, targetLinear);
        end = System.nanoTime();
        double linearSearchTime = (end - start) / 1_000_000.0;

        // 3. Cek Waktu Binary Search (Mencari elemen yang sama untuk perbandingan)
        start = System.nanoTime();
        ArrayOperations.binarySearch(arr, currentSize, targetLinear);
        end = System.nanoTime();
        double binarySearchTime = (end - start) / 1_000_000.0;

        // 4. Cek Waktu Penyisipan (Insert di tengah-tengah array, indeks 500)
        start = System.nanoTime();
        ArrayOperations.insert(arr, currentSize, 9999, 500);
        end = System.nanoTime();
        currentSize++; // Ukuran bertambah setelah disisip
        double insertTime = (end - start) / 1_000_000.0;

        // 5. Cek Waktu Penghapusan (Delete kembali elemen di indeks 500)
        start = System.nanoTime();
        ArrayOperations.delete(arr, currentSize, 500);
        end = System.nanoTime();
        currentSize--; // Ukuran berkurang setelah didelete
        double deleteTime = (end - start) / 1_000_000.0;

        // --- MENAMPILKAN TABEL HASIL WAKTU EKSEKUSI ---
        System.out.println("\n-------------------------------------------------------------");
        System.out.printf("%-38s | %-20s\n", "Jenis Operasi pada Array", "Waktu Eksekusi (ms)");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-38s | %-20.4f\n", "Traversal (Menampilkan Isi Array)", traversalTime);
        System.out.printf("%-38s | %-20.4f\n", "Pencarian Nilai (Linear Search)", linearSearchTime);
        System.out.printf("%-38s | %-20.4f\n", "Pencarian Nilai (Binary Search)", binarySearchTime);
        System.out.printf("%-38s | %-20.4f\n", "Penyisipan Nilai ke Dalam Array", insertTime);
        System.out.printf("%-38s | %-20.4f\n", "Penghapusan Nilai dari Array", deleteTime);
        System.out.println("-------------------------------------------------------------");
    }
}
