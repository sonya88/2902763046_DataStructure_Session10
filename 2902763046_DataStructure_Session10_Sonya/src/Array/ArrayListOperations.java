package Array;

import java.util.ArrayList;
import java.util.Collections;


public class ArrayListOperations {
    
    // 1. MENAMBAHKAN ELEMEN: Memasukkan elemen ke ujung akhir list
    public static void addElement(ArrayList<Integer> list, int element) {
        list.add(element);
    }

    // MENYISIPKAN ELEMEN: Menyisipkan data pada indeks spesifik secara dinamis
    public static void insertElement(ArrayList<Integer> list, int element, int index) {
        list.add(index, element);
    }

    // 2. MENGHAPUS ELEMEN: Mengeluarkan data berdasarkan indeks posisi
    public static void deleteElement(ArrayList<Integer> list, int index) {
        list.remove(index);
    }

    // 3. PENCARIAN ELEMEN: Memanfaatkan linear search bawaan API Collection (indexOf)
    public static int searchElement(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    // 4. PENGURUTAN (SORTING): Mengurutkan data secara Ascending (Kompleksitas: O(N log N))
    public static void sortList(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}
