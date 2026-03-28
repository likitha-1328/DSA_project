package dsa_project;

import java.io.*;

public class FileManager {

	static String FILE = "src/dsa_project/students.txt";

    public static void writeToFile(Student[] arr) {
        try {
            File file = new File(FILE);

            System.out.println("Writing to: " + file.getAbsolutePath());

            FileWriter fw = new FileWriter(file); // overwrite mode

            for (Student s : arr) {
                fw.write(s.toFileString() + "\n");
            }

            fw.flush();   // VERY IMPORTANT
            fw.close();

            System.out.println("✅ Data successfully written!");

        } catch (Exception e) {
            System.out.println("❌ Error writing file");
            e.printStackTrace();
        }
    }

    public static void readFromFile(StudentList list, HashTable hash, MaxPriority pq) {
        try {
            File file = new File(FILE);

            if (!file.exists()) {
                System.out.println("No previous file found.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                Student s = Student.fromFileString(line);
                list.insert(s);
                hash.insert(s);
                pq.enqueue(s);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error reading file");
        }
    }
}