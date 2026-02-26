public class Student implements Gradable, Comparable<Student> {

    private int id;
    private String name;
    private int[] marks;

    // Constructor with validation
    public Student(int id, String name, int[] marks) {

        this.id = id;
        this.name = name;

        // Check marks count
        if (marks.length != 5) {
            throw new IllegalArgumentException("Marks must be for 5 subjects");
        }

        // Validate marks range
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 0 || marks[i] > 100) {
                throw new IllegalArgumentException("Invalid marks entered. Marks must be between 0 and 100");
            }
        }

        this.marks = marks;
    }

    public double calculateTotal() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return total;
    }

    public double calculatePercentage() {
        return calculateTotal() / 5;
    }

    public char assignGrade() {

        double per = calculatePercentage();

        if (per >= 80)
            return 'A';
        else if (per >= 60)
            return 'B';
        else if (per >= 40)
            return 'C';
        else
            return 'F';
    }

    public String toFileString() {
        return id + "," + name + "," +
                marks[0] + "," + marks[1] + "," +
                marks[2] + "," + marks[3] + "," +
                marks[4];
    }

    public static Student fromFileString(String line) {

        String[] data = line.split(",");

        int id = Integer.parseInt(data[0]);
        String name = data[1];

        int[] marks = new int[5];
        for (int i = 0; i < 5; i++) {
            marks[i] = Integer.parseInt(data[i + 2]);
        }

        return new Student(id, name, marks);
    }

    public int compareTo(Student s) {
        return Double.compare(s.calculatePercentage(), this.calculatePercentage());
    }

    public String toString() {
        return id + " " + name +
                " Total=" + calculateTotal() +
                " Percentage=" + calculatePercentage() +
                " Grade=" + assignGrade();
    }
}