package encapsulation;

public class Student {
    private int rollNumber;
    private String name;
    private double mark;

    public Student(int rollNumber, String name, double mark) {
        this.mark = mark;
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public void displayGrade() {
        String grade;

        if (mark > 90) {
            grade = "A+";
        } else if (mark > 80) {
            grade = "A";
        } else if (mark > 70) {
            grade = "B";
        } else if (mark > 60) {
            grade = "C";
        } else if (mark > 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("Student " + name + " (Roll No: " + rollNumber + ") has scored " + mark + " marks and received grade " + grade + ".");
    }
}
