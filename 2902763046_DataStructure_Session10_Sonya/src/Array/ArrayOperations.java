package Array;


public class ArrayOperations {
    
    // 1. TRAVERSAL: Menampilkan seluruh isi elemen array aktif
    public static void traverse(int[] arr, int size) {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // 2a. LINEAR SEARCH: Mencari elemen secara sekuensial dari awal (Kompleksitas: O(N))
    public static int linearSearch(int[] arr, int size, int target) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == target) {
                return i; // Mengembalikan indeks jika ditemukan
            }
        }
        return -1; // Mengembalikan -1 jika data tidak ada
    }

    // 2b. BINARY SEARCH: Mencari elemen secara efisien dengan membagi dua wilayah data (Kompleksitas: O(log N))
    // Syarat: Array wajib dalam kondisi terurut (Sorted)
    public static int binarySearch(int[] arr, int size, int target) {
        int low = 0;
        int high = size - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2; // Mencegah terjadinya integer overflow
            
            if (arr[mid] == target) {
                return mid; // Data ditemukan
            }
            if (arr[mid] < target) {
                low = mid + 1; // Cari di belahan kanan
            } else {
                high = mid - 1; // Cari di belahan kiri
            }
        }
        return -1; 
    }

    // 3. PENYISIPAN (INSERTION): Menyisipkan elemen pada indeks tertentu
    // Memanfaatkan System.arraycopy() untuk menggeser memori blok secara cepat
    public static void insert(int[] arr, int size, int element, int index) {
        if (size - index >= 0) {
            // Menggeser data dari indeks tujuan ke arah kanan sebesar 1 slot
            System.arraycopy(arr, index, arr, index + 1, size - index);
        }
        arr[index] = element; // Mengisi slot kosong dengan elemen baru
    }

    // 4. PENGHAPUSAN (DELETION): Menghapus elemen pada indeks tertentu
    public static void delete(int[] arr, int size, int index) {
        if (index >= 0 && index < size) {
            // Menggeser data setelah indeks tujuan ke arah kiri sebesar 1 slot
            System.arraycopy(arr, index + 1, arr, index, size - index - 1);
            arr[size - 1] = 0; // Mengosongkan data sisa pada akhir indeks aktif
        }
    }
}
