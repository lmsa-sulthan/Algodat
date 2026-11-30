import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class HeapTreeTraversal {
    private List<Integer> heap;

    public HeapTreeTraversal() {
        this.heap = new ArrayList<>();
    }

    public void insert(int value) {
        heap.add(value);
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (heap.get(index) > heap.get(parentIndex)) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void preOrder() {
        System.out.print("PreOrder    : ");
        preOrderHelper(0);
        System.out.println();
    }

    private void preOrderHelper(int index) {
        if (index >= heap.size()) {
            return;
        }
        System.out.print(heap.get(index) + " ");
        preOrderHelper(2 * index + 1);
        preOrderHelper(2 * index + 2);
    }

    public void inOrder() {
        System.out.print("InOrder     : ");
        inOrderHelper(0);
        System.out.println();
    }

    private void inOrderHelper(int index) {
        if (index >= heap.size()) {
            return;
        }
        inOrderHelper(2 * index + 1);
        System.out.print(heap.get(index) + " ");
        inOrderHelper(2 * index + 2);
    }

    public void postOrder() {
        System.out.print("PostOrder   : ");
        postOrderHelper(0);
        System.out.println();
    }

    private void postOrderHelper(int index) {
        if (index >= heap.size()) {
            return;
        }
        postOrderHelper(2 * index + 1);
        postOrderHelper(2 * index + 2);
        System.out.print(heap.get(index) + " ");
    }

    public void levelOrder() {
        System.out.print("Level Order : ");
        if (heap.isEmpty()) {
            System.out.println();
            return;
        }

        Queue<Integer> queue = new LinkedList<>();
        queue.add(0); // Mulai dari index root (0)

        while (!queue.isEmpty()) {
            int currentIndex = queue.poll();
            System.out.print(heap.get(currentIndex) + " ");

            int leftChild = 2 * currentIndex + 1;
            int rightChild = 2 * currentIndex + 2;

            if (leftChild < heap.size()) {
                queue.add(leftChild);
            }
            if (rightChild < heap.size()) {
                queue.add(rightChild);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        HeapTreeTraversal maxHeap = new HeapTreeTraversal();

        int[] data = {50, 30, 40, 10, 20, 15, 60};
        for (int num : data) {
            maxHeap.insert(num);
        }

        System.out.println("Representasi Array Heap: " + maxHeap.heap);
        System.out.println("------------------------------------------");
        maxHeap.preOrder();
        maxHeap.inOrder();
        maxHeap.postOrder();
        maxHeap.levelOrder();
    }
}