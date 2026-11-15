# Sorting Assignment

Enam algoritma sorting dasar dalam Java, dibuat untuk mata kuliah **Algoritma dan Struktur Data (Algodat)**.
Bubble, selection, insertion, shell, merge, dan quick sort masing-masing ditulis manual dalam satu class,
dan `Main` adalah program sederhana yang menjalankan keenamnya pada data yang sama.

## Isi

| File | Keterangan |
|---|---|
| `BubbleSort.java` | Bandingkan dua elemen bersebelahan, tukar jika salah urutan |
| `SelectionSort.java` | Cari elemen terkecil, taruh di posisi yang tepat |
| `InsertionSort.java` | Sisipkan elemen unsorted ke bagian sorted |
| `ShellSort.java` | Insertion sort dengan gap yang dikecilkan (n/2, n/4, ... 1) |
| `MergeSort.java` | Divide and conquer: bagi, urutkan, gabungkan |
| `QuickSort.java` | Partisi dengan pivot, lalu rekursif ke sub-list kiri dan kanan |
| `Main.java` | Menjalankan semua algoritma pada data `{4, 8, 2, 7, 9, 6, 5, 1, 3}` |

## Cara menjalankan

```
javac *.java
java Main
```

## Contoh output

```
Data awal : [4, 8, 2, 7, 9, 6, 5, 1, 3]

Bubble Sort    : [1, 2, 3, 4, 5, 6, 7, 8, 9]
Selection Sort : [1, 2, 3, 4, 5, 6, 7, 8, 9]
Insertion Sort : [1, 2, 3, 4, 5, 6, 7, 8, 9]
Shell Sort     : [1, 2, 3, 4, 5, 6, 7, 8, 9]
Merge Sort     : [1, 2, 3, 4, 5, 6, 7, 8, 9]
Quick Sort     : [1, 2, 3, 4, 5, 6, 7, 8, 9]
```
