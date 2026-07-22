/** Demonstrates Person -> Student -> GradStudent multilevel inheritance. */
public class UniversityInheritanceDemo {
    public static void main(String[] args) {
        GradStudent gradStudent = new GradStudent("Ananya", 21, "GS-101", 9.2, "AI in Healthcare");
        System.out.println(gradStudent);
        System.out.println("GradStudent IS-A Student: " + (gradStudent instanceof Student));
        System.out.println("GradStudent IS-A Person: " + (gradStudent instanceof Person));
    }

    static class Person {
        private final String name;
        private final int age;
        Person(String name, int age) { this.name = name; this.age = age; }
        @Override public String toString() { return "Person{name='" + name + "', age=" + age + "}"; }
    }

    static class Student extends Person {
        private final String studentId;
        private final double gpa;
        Student(String name, int age, String studentId, double gpa) {
            super(name, age);
            this.studentId = studentId;
            this.gpa = gpa;
        }
        @Override public String toString() {
            return "Student{" + super.toString() + ", studentId='" + studentId + "', gpa=" + gpa + "}";
        }
    }

    static class GradStudent extends Student {
        private final String thesis;
        GradStudent(String name, int age, String studentId, double gpa, String thesis) {
            super(name, age, studentId, gpa);
            this.thesis = thesis;
        }
        @Override public String toString() { return "GradStudent{" + super.toString() + ", thesis='" + thesis + "'}"; }
    }
}
