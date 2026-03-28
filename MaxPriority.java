package dsa_project;

class Node2 {
    Student data;
    Node2 link;

    Node2(Student d) {
        data = d;
    }
}

public class MaxPriority {
    Node2 front = null;

    public void enqueue(Student s) {
        Node2 n = new Node2(s);

        if (front == null || s.cgpa >= front.data.cgpa) {
            n.link = front;
            front = n;
            return;
        }

        Node2 t = front;
        while (t.link != null && t.link.data.cgpa >= s.cgpa)
            t = t.link;

        n.link = t.link;
        t.link = n;
    }

    public Student dequeue() {
        if (front == null) return null;
        Student s = front.data;
        front = front.link;
        return s;
    }

    public boolean isEmpty() {
        return front == null;
    }
}