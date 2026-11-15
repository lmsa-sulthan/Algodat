import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[] data = {4, 8, 2, 7, 9, 6, 5, 1, 3};

        System.out.println("Data awal : " + Arrays.toString(data));
        System.out.println();

        int[] a = data.clone();
        BubbleSort.sort(a);
        System.out.println("Bubble Sort    : " + Arrays.toString(a));

        a = data.clone();
        SelectionSort.sort(a);
        System.out.println("Selection Sort : " + Arrays.toString(a));

        a = data.clone();
        InsertionSort.sort(a);
        System.out.println("Insertion Sort : " + Arrays.toString(a));

        a = data.clone();
        ShellSort.sort(a);
        System.out.println("Shell Sort     : " + Arrays.toString(a));

        a = data.clone();
        MergeSort.sort(a);
        System.out.println("Merge Sort     : " + Arrays.toString(a));

        a = data.clone();
        QuickSort.sort(a);
        System.out.println("Quick Sort     : " + Arrays.toString(a));
    }
}
