public class QuickSort {

    public static void sort(int[] data) {
        quickSort(data, 0, data.length - 1);
    }

    private static void quickSort(int[] data, int lb, int ub) {
        if (lb < ub) {
            int pivotIndex = partisi(data, lb, ub);
            quickSort(data, lb, pivotIndex - 1);
            quickSort(data, pivotIndex + 1, ub);
        }
    }

    // pivot = elemen pertama (data[lb])
    private static int partisi(int[] data, int lb, int ub) {
        int p = data[lb];
        int cariBesar = lb + 1;
        int cariKecil = ub;

        while (true) {
            while (cariBesar <= cariKecil && data[cariBesar] <= p) {
                cariBesar++;
            }
            while (data[cariKecil] > p) {
                cariKecil--;
            }
            if (cariBesar > cariKecil) {
                break;
            }
            int temp = data[cariBesar];
            data[cariBesar] = data[cariKecil];
            data[cariKecil] = temp;
        }

        data[lb] = data[cariKecil];
        data[cariKecil] = p;
        return cariKecil;
    }
}
