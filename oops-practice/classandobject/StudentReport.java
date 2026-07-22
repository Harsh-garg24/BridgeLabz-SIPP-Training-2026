/** Level 2: calculates and displays a student's grade. */
public class StudentReport {
    public static void main(String[] args) {
        Student student = new Student("Rahul", 25, 82);
        student.displayDetails();
    }
}

class Student {
    private String name;
    private int rollNumber;
    private double marks;
    public Student(String name, int rollNumber, double marks) {
        this.name = name; this.rollNumber = rollNumber; this.marks = marks;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }
    public String calculateGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }
    public void displayDetails() {
        System.out.println("Name: " + name + ", Roll: " + rollNumber + ", Marks: " + marks
                + ", Grade: " + calculateGrade());
    }
}
