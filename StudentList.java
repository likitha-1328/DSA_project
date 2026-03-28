package dsa_project;

class Node {
    Student data;
    Node next;

    Node(Student s) {
        data = s;
    }
}

public class StudentList {
    Node head;

    public void insert(Student s) {
        Node n = new Node(s);
        if (head == null) head = n;
        else {
            Node t = head;
            while (t.next != null) t = t.next;
            t.next = n;
        }
    }

    public void delete(int roll) {
        if (head == null) return;

        if (head.data.rollNo == roll) {
            head = head.next;
            return;
        }

        Node t = head;
        while (t.next != null && t.next.data.rollNo != roll)
            t = t.next;

        if (t.next != null)
            t.next = t.next.next;
    }

    public Student[] toArray() {
        int c = 0;
        Node t = head;
        while (t != null) { c++; t = t.next; }

        Student[] arr = new Student[c];
        t = head;
        int i = 0;
        while (t != null) {
            arr[i++] = t.data;
            t = t.next;
        }
        return arr;
    }
}
