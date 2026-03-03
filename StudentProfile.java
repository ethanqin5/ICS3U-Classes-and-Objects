public class Student {
    String name;
    int gradeLevel;
    double average;

    void displayStudentInfo() {
        System.out.println("Name: " + name);
        System.out.println("Grade Level: " + gradeLevel);
        System.out.println("Average: " + average);
        System.out.println();
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Ethan";
        s1.gradeLevel = 11;
        s1.average = 99.5;

        Student s2 = new Student();
        s2.name = "Mithil";
        s2.gradeLevel = 11;
        s2.average = 50.3;

        s1.displayStudentInfo();
        s2.displayStudentInfo();
    }
}