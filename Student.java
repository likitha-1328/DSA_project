package dsa_project;

public class Student {
    int rollNo;
    String name, year, branch, teacher;
    int attendance;
    double cgpa;

    public Student(int r, String n, String y, String b, int a, double c) {
        rollNo = r;
        name = n;
        year = y;
        branch = b;
        attendance = a;
        cgpa = c;
        teacher = "Not Assigned";
    }

    public void display() {
        System.out.println(rollNo + " | " + name + " | CGPA: " + cgpa +
                " | Attendance: " + attendance + "% | " + teacher);
    }

    public String toFileString() {
        return rollNo + "," + name + "," + year + "," + branch + "," +
                attendance + "," + cgpa + "," + teacher;
    }

    public static Student fromFileString(String line) {
        String[] p = line.split(",");
        Student s = new Student(
                Integer.parseInt(p[0]),
                p[1], p[2], p[3],
                Integer.parseInt(p[4]),
                Double.parseDouble(p[5])
        );
        s.teacher = p[6];
        return s;
    }
}
