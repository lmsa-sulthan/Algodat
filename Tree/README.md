# Implementasi Tree Traversal pada Heap Tree (Java)

Repositori ini berisi implementasi struktur data **Binary Heap (Max-Heap)** beserta empat metode penelusuran pohon (**Tree Traversal**), yaitu **PreOrder**, **InOrder**, **PostOrder**, dan **Level Order** menggunakan bahasa pemrograman Java.

---

## Deskripsi & Konsep Implementasi

Karena *Binary Heap* selalu berbentuk *complete binary tree*, struktur data ini direpresentasikan secara efisien menggunakan `ArrayList<Integer>` tanpa memerlukan pointer eksplisit. Untuk setiap elemen pada indeks `i`:
* **Parent:** `(i - 1) / 2`
* **Left Child:** `2 * i + 1`
* **Right Child:** `2 * i + 2`

### Fitur Utama
1. **Max-Heap Insertion (`insert` & `heapifyUp`):** Menambahkan elemen baru ke dalam *heap* dan melakukan penyesuaian posisi ke atas (*heapify-up*) agar nilai *parent* selalu lebih besar atau sama dengan *child*.
2. **PreOrder Traversal (`Root -> Left -> Right`):** Mengunjungi node saat ini terlebih dahulu, diikuti sub-pohon kiri, lalu sub-pohon kanan secara rekursif.
3. **InOrder Traversal (`Left -> Root -> Right`):** Mengunjungi sub-pohon kiri terlebih dahulu, mencetak node saat ini, lalu menelusuri sub-pohon kanan secara rekursif.
4. **PostOrder Traversal (`Left -> Right -> Root`):** Menelusuri sub-pohon kiri dan kanan secara rekursif terlebih dahulu, baru mengunjungi node saat ini.
5. **Level Order Traversal (Breadth-First):** Menggunakan struktur antrean (`Queue`) untuk menelusuri seluruh node tingkat demi tingkat dari *root* hingga level terbawah.

---

## Struktur Proyek

```text
├── HeapTreeTraversal.java   # Kode sumber utama implementasi Max-Heap & Traversal
└── README.md                # Dokumentasi proyek
```

---

## Cara Menjalankan Program

### Prasyarat
* **Java Development Kit (JDK)** versi 8 atau yang lebih baru sudah terpasang di sistem.

### Langkah Kompilasi & Eksekusi
1. Buka terminal atau command prompt, lalu arahkan ke direktori tempat file disimpan.
2. Kompilasi file Java:
   ```bash
   javac HeapTreeTraversal.java
   ```
3. Jalankan program:
   ```bash
   java HeapTreeTraversal
   ```

---

## Contoh Visualisasi & Output

Dengan input data `{50, 30, 40, 10, 20, 15, 60}`, struktur **Max-Heap** yang terbentuk adalah:

```text
        60
       /  \
     30    50
    / \    / \
   10 20  15 40
```

Hasil keluaran pada konsol:

```text
Representasi Array Heap: [60, 30, 50, 10, 20, 15, 40]
------------------------------------------
PreOrder    : 60 30 10 20 50 15 40 
InOrder     : 10 30 20 60 15 50 40 
PostOrder   : 10 20 30 15 40 50 60 
Level Order : 60 30 50 10 20 15 40 
```

---

## Analisis Kompleksitas

| Operasi | Kompleksitas Waktu | Kompleksitas Ruang | Keterangan |
| :--- | :---: | :---: | :--- |
| `insert()` | $O(\log n)$ | $O(1)$ | Tinggi pohon *complete binary tree* adalah $\lfloor \log_2 n \rfloor$ |
| `preOrder()` | $O(n)$ | $O(\log n)$ | Mengunjungi semua node; ruang untuk *call stack* rekursi |
| `inOrder()` | $O(n)$ | $O(\log n)$ | Mengunjungi semua node; ruang untuk *call stack* rekursi |
| `postOrder()` | $O(n)$ | $O(\log n)$ | Mengunjungi semua node; ruang untuk *call stack* rekursi |
| `levelOrder()` | $O(n)$ | $O(n)$ | Menggunakan `Queue` yang dapat menampung hingga $n/2$ node |