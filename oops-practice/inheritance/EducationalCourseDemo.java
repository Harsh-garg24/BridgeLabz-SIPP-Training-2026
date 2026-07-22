/** Demonstrates Course -> OnlineCourse -> PaidOnlineCourse. */
public class EducationalCourseDemo {
    public static void main(String[] args) {
        PaidOnlineCourse course = new PaidOnlineCourse("Java", 12, "BridgeLabz", true, 5000, 10);
        course.displayDetails();
    }
    static class Course {
        protected final String courseName;
        protected final int duration;
        Course(String courseName, int duration) { this.courseName = courseName; this.duration = duration; }
    }
    static class OnlineCourse extends Course {
        protected final String platform;
        protected final boolean isRecorded;
        OnlineCourse(String courseName, int duration, String platform, boolean isRecorded) {
            super(courseName, duration); this.platform = platform; this.isRecorded = isRecorded;
        }
    }
    static class PaidOnlineCourse extends OnlineCourse {
        private final double fee, discount;
        PaidOnlineCourse(String courseName, int duration, String platform, boolean isRecorded, double fee, double discount) {
            super(courseName, duration, platform, isRecorded); this.fee = fee; this.discount = discount;
        }
        void displayDetails() {
            System.out.println(courseName + " on " + platform + ": Rs. " + (fee * (1 - discount / 100)));
        }
    }
}
