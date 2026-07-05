package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class Comparison {
    public static void main(String[] args) {
        
        // ==========================================
        // 1. DEMO OUTPUT (SESUAI CONTOH KASUS TUGAS)
        // ==========================================
        System.out.println("=== DEMO OPERASI DASAR ===");
        
        // Setup awal Array (Kapasitas maksimum 10, diisi 5 data)
        int[] demoArray = new int[10];
        demoArray[0] = 10; demoArray[1] = 20; demoArray[2] = 30; demoArray[3] = 40; demoArray[4] = 50;
        int arraySize = 5;

        // Setup awal ArrayList
        ArrayList<Integer> demoList = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        // Eksekusi Traversal
        System.out.print("Array Traversal: ");
        ArrayOperations.traverse(demoArray, arraySize);
        System.out.println("ArrayList Traversal: " + demoList);

        // Eksekusi Pencarian nilai 30
        System.out.println("\nPencarian 30 dalam Array: Ditemukan di indeks " + ArrayOperations.linearSearch(demoArray, arraySize, 30));
        System.out.println("Pencarian 30 dalam ArrayList: Ditemukan di indeks " + ArrayListOperations.searchElement(demoList, 30));

        // Eksekusi Penyisipan elemen 25 pada indeks ke-2
        ArrayOperations.insert(demoArray, arraySize, 25, 2);
        arraySize++; // Ukuran representatif array bertambah
        ArrayListOperations.insertElement(demoList, 25, 2);

        System.out.print("\nArray setelah penyisipan elemen 25: ");
        ArrayOperations.traverse(demoArray, arraySize);
        System.out.println("ArrayList setelah penyisipan elemen 25: " + demoList);


        // ==========================================
        // 2. PENGUJIAN KINERJA DATA BESAR (1.000 ELEMEN)
        // ==========================================
        System.out.println("\n=== ANALISIS KINERJA (1,000 ELEMEN) ===");
        int N = 1000;
        int[] bigArray = new int[N + 5]; // Space ekstra untuk operasi tulis/sisip
        ArrayList<Integer> bigList = new ArrayList<>();

        // Mengisi kedua struktur data secara seragam
        for (int i = 0; i < N; i++) {
            bigArray[i] = i * 2;
            bigList.add(i * 2);
        }

        int targetCari = N; // Angka tengah sebagai representasi nilai pencarian
        
        // --- Benchmark Waktu Pencarian ---
        long start = System.nanoTime();
        ArrayOperations.linearSearch(bigArray, N, targetCari);
        long end = System.nanoTime();
        double arraySearchTime = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        ArrayListOperations.searchElement(bigList, targetCari);
        end = System.nanoTime();
        double listSearchTime = (end - start) / 1_000_000.0;

        // --- Benchmark Waktu Penyisipan di Tengah ---
        start = System.nanoTime();
        ArrayOperations.insert(bigArray, N, 9999, 500);
        end = System.nanoTime();
        double arrayInsertTime = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        ArrayListOperations.insertElement(bigList, 9999, 500);
        end = System.nanoTime();
        double listInsertTime = (end - start) / 1_000_000.0;

        // Cetak Tabel Hasil Perbandingan Performa ke Konsol
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-22s | %-15s | %-15s\n", "Operasi Dasar", "Array (ms)", "ArrayList (ms)");
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-22s | %-15.4f | %-15.4f\n", "Pencarian (Linear)", arraySearchTime, listSearchTime);
        System.out.printf("%-22s | %-15.4f | %-15.4f\n", "Penyisipan (Tengah)", arrayInsertTime, listInsertTime);
        System.out.println("---------------------------------------------------------");
    }
}
