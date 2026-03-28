package dsa_project;

class HashNode {
    Student data;
    HashNode next;

    HashNode(Student s) {
        data = s;
    }
}

public class HashTable {
    int size = 10;
    HashNode[] table = new HashNode[size];

    int hash(String name) {
        int sum = 0;
        for (int i = 0; i < name.length(); i++)
            sum += name.charAt(i);
        return sum % size;
    }

    public void insert(Student s) {
        int index = hash(s.name);
        HashNode n = new HashNode(s);

        if (table[index] == null) table[index] = n;
        else {
            HashNode t = table[index];
            while (t.next != null) t = t.next;
            t.next = n;
        }
    }

    public Student search(String name) {
        int index = hash(name);
        HashNode t = table[index];

        while (t != null) {
            if (t.data.name.equals(name))
                return t.data;
            t = t.next;
        }
        return null;
    }
}