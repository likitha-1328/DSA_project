package dsa_project;

import java.util.*;
import java.io.File;

public class SearchApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        StudentList list = new StudentList();
        HashTable hash = new HashTable();
        MaxPriority pq = new MaxPriority();

        // Load old data from file
        FileManager.readFromFile(list, hash, pq);

        System.out.print("Enter number of new students: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            int roll = rand.nextInt(9000) + 1000;

            System.out.println("\nRoll: " + roll);
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Year: ");
            String year = sc.nextLine();

            System.out.print("Branch: ");
            String branch = sc.nextLine();

            System.out.print("Attendance: ");
            int att = Integer.parseInt(sc.nextLine());

            System.out.print("CGPA: ");
            double cg = Double.parseDouble(sc.nextLine());

            Student s = new Student(roll, name, year, branch, att, cg);

            list.insert(s);
            hash.insert(s);
            pq.enqueue(s);
        }

        // Teacher Allocation
        String[] teachers = {"A", "B", "C", "D", "E"};
        int[] count = new int[5];

        while (!pq.isEmpty()) {
            Student s = pq.dequeue();

            for (int i = 0; i < 5; i++) {
                if (count[i] < 2) {
                    s.teacher = "Teacher " + teachers[i];
                    count[i]++;
                    break;
                }
            }
        }

        int ch;  // ✅ declared only once

        while (true) {

            System.out.println("\n1.Sort Name (Heap)");
            System.out.println("2.Sort Roll");
            System.out.println("3.Sort CGPA");
            System.out.println("4.Search by Name");
            System.out.println("5.Search by Roll");
            System.out.println("6.<75 Attendance");
            System.out.println("7.Delete");
            System.out.println("8.Save to File");
            System.out.println("9.Exit");

            System.out.print("Enter choice: ");
            ch = Integer.parseInt(sc.nextLine()); // ✅ no duplicate

            Student[] arr = list.toArray();

            switch (ch) {

                case 1:
                    HeapSort.sortName(arr);
                    for (Student s : arr) s.display();
                    break;

                case 2:
                    SelectionSort.sortRoll(arr);
                    for (Student s : arr) s.display();
                    break;

                case 3:
                    SelectionSort.sortCGPA(arr);
                    for (Student s : arr) s.display();
                    break;

                case 4:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    Student f = hash.search(name);
                    if (f != null) f.display();
                    else System.out.println("Not Found");
                    break;

                case 5:
                    System.out.print("Enter Roll: ");
                    int key = Integer.parseInt(sc.nextLine());
                    SelectionSort.sortRoll(arr);
                    int idx = BinarySearch.search(arr, key);
                    if (idx != -1) arr[idx].display();
                    else System.out.println("Not Found");
                    break;

                case 6:
                    for (Student s : arr)
                        if (s.attendance < 75)
                            s.display();
                    break;

                case 7:
                    System.out.print("Enter Roll: ");
                    int d = Integer.parseInt(sc.nextLine());
                    list.delete(d);
                    System.out.println("Deleted");
                    break;

                case 8:
                    System.out.println("Saving to file...");
                    FileManager.writeToFile(arr);
                    System.out.println("✅ Data saved!");
                    break;

                case 9:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
