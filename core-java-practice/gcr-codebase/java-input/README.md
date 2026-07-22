# Java Input, I/O, and LeetCode Exercises

Each `.java` file is standalone. Compile from this directory with:

```powershell
javac *.java
```

The file-based programs look for their input files in the directory from which you run them:

- `student_results.txt` uses `Name,mark,mark,...` rows.
- `feedback.txt` has one feedback message per line (first five are checked).
- `bill.txt`, `emails.txt`, and `inventory.txt` each have one record per line.
- `DailyExpenseLogger` appends to `expenses.txt` and `SchoolResultPortal` appends report cards to `report_cards.txt`.
- `EmployeeSkillAssignment` creates `employee.ser` while demonstrating serialization.
