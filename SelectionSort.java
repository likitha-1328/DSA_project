package dsa_project;

public class SelectionSort {

    public static void sortRoll(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j].rollNo < arr[min].rollNo)
                    min = j;

            Student t = arr[i];
            arr[i] = arr[min];
            arr[min] = t;
        }
    }

    public static void sortCGPA(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j].cgpa > arr[max].cgpa)
                    max = j;

            Student t = arr[i];
            arr[i] = arr[max];
            arr[max] = t;
        }
    }
}
