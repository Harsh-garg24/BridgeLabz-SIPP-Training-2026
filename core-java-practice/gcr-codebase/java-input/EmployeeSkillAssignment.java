import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Finds skill-score teams and serializes/retrieves an employee record. */
public class EmployeeSkillAssignment {
    private static class Employee implements Serializable {
        private static final long serialVersionUID = 1L;
        private final int employeeId;
        private final String name;
        private final String department;
        private final double salary;

        Employee(int employeeId, String name, String department, double salary) {
            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Employee ID: " + employeeId + ", Name: " + name
                    + ", Department: " + department + ", Salary: " + salary;
        }
    }

    private static void findTeams(int[] scores, int index, int target,
                                  List<Integer> team, List<List<Integer>> teams) {
        if (target == 0) {
            teams.add(new ArrayList<>(team));
            return;
        }
        for (int i = index; i < scores.length; i++) {
            if (scores[i] <= target) {
                team.add(scores[i]);
                findTeams(scores, i + 1, target - scores[i], team, teams);
                team.remove(team.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Employee ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Department: ");
            String department = scanner.nextLine();
            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            System.out.print("Number of skill scores: ");
            int count = scanner.nextInt();
            int[] scores = new int[count];
            for (int i = 0; i < count; i++) {
                System.out.print("Skill score " + (i + 1) + ": ");
                scores[i] = scanner.nextInt();
            }
            System.out.print("Target skill score: ");
            int target = scanner.nextInt();

            Employee employee = new Employee(id, name, department, salary);
            try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("employee.ser"))) {
                output.writeObject(employee);
            }
            try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("employee.ser"))) {
                System.out.println("Recovered employee: " + input.readObject());
            }

            List<List<Integer>> teams = new ArrayList<>();
            findTeams(scores, 0, target, new ArrayList<>(), teams);
            System.out.println("Teams with target score: " + teams);
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Employee data could not be processed.");
        }
    }
}
