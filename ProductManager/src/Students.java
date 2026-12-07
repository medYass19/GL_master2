
import java.util.*;
import java.io.File;
import javax.xml.parsers.*;
import org.w3c.dom.*;

/**
 * Student Management System.
 * This class provides operations for loading student records,
 * searching for students, and calculating their academic averages.
 * Student records are stored in an external XML file named
 * students.xml.
 * Academic marks are expected to be between 0 and 20.
 */
public class Students {

    final List<Student> students = new ArrayList<>();

    /**
     * Loads student records from the XML data file.

     * Requirements:
     * - Read student records from students.xml.
     * - Each student must have an ID, name, and three marks.
     * - Existing records must be replaced when the file is loaded again.
     *
     * @throws Exception if the file cannot be read or its content
     *                   cannot be processed.
     */
    public void loadStudents() throws Exception {

        students.clear();

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        DocumentBuilder builder =
                factory.newDocumentBuilder();

        Document document =
                builder.parse(new File("Students.xml"));

        NodeList nodes =
                document.getElementsByTagName("student");

        for (int i = 0; i < nodes.getLength(); i++) {

            Element element = (Element) nodes.item(i);

            int id = Integer.parseInt(
                    element.getElementsByTagName("id")
                            .item(0).getTextContent());

            String name =
                    element.getElementsByTagName("name")
                            .item(0).getTextContent();

            double mark1 = Double.parseDouble(
                    element.getElementsByTagName("mark1")
                            .item(0).getTextContent());

            double mark2 = Double.parseDouble(
                    element.getElementsByTagName("mark2")
                            .item(0).getTextContent());

            double mark3 = Double.parseDouble(
                    element.getElementsByTagName("mark3")
                            .item(0).getTextContent());

            students.add(
                    new Student(id, name, mark1, mark2, mark3)
            );
        }
    }

    /**
     * Searches for a student using their name.

     * Requirements:
     * - Return the corresponding student if found.
     * - The search must not depend on letter capitalization.
     * - Return null if no matching student exists.
     *
     * @param name the name of the student to search for.
     * @return the matching student, or null if not found.
     */
    public Student findStudent(String name) {

        return students.stream()
                .filter(s -> s.name.equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    /**
     * Calculates the academic average of a student.

     * Requirements:
     * - Calculate the average using the student's three marks.
     * - Return -1 if the student does not exist.
     * - The result must be expressed on a scale of 0 to 20
     *   when all marks are valid.
     *
     * @param name the name of the student.
     * @return the student's average, or -1 if not found.
     */
    public double calculateAverage(String name) {

        Student student = findStudent(name);

        if (student == null) {
            return -1;
        }

        return (student.mark1 + student.mark2 +
                student.mark3) / 3;
    }

    /**
     * Represents a student record.
     */
    public static class Student {

        public int id;
        public String name;
        public double mark1;
        public double mark2;
        public double mark3;

        public Student(int id, String name,
                       double mark1, double mark2,
                       double mark3) {

            this.id = id;
            this.name = name;
            this.mark1 = mark1;
            this.mark2 = mark2;
            this.mark3 = mark3;
        }
    }
}
