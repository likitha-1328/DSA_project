package dsa_project;

public class HeapSort {

    static void heapify(Student[] arr, int n, int i) {
        int largest = i;
        int l = 2*i+1, r = 2*i+2;

        if (l < n && arr[l].name.compareTo(arr[largest].name) > 0)
            largest = l;

        if (r < n && arr[r].name.compareTo(arr[largest].name) > 0)
            largest = r;

        if (largest != i) {
            Student t = arr[i];
            arr[i] = arr[largest];
            arr[largest] = t;
            heapify(arr, n, largest);
        }
    }

    public static void sortName(Student[] arr) {
        int n = arr.length;

        for (int i = n/2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        for (int i = n-1; i > 0; i--) {
            Student t = arr[0];
            arr[0] = arr[i];
            arr[i] = t;
            heapify(arr, i, 0);
        }
    }
}