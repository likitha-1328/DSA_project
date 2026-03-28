package dsa_project;

public class BinarySearch {

    public static int search(Student[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid].rollNo == key) return mid;
            else if (arr[mid].rollNo < key) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}