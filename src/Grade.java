public class Grade {
    private Student student;
    private Course course;
    private int score;

    public Grade(Student student, Course course, int score) {
        this.student = student;
        this.course = course;
        this.score = score;
        student.addGrade(this);
    }

    public String getLetter() {
        if (score >= 85) return "A";
        else if (score >= 80) return "A-";
        else if (score >= 75) return "B+";
        else if (score >= 70) return "B";
        else if (score >= 65) return "B-";
        else if (score >= 60) return "C+";
        else if (score >= 55) return "C";
        else if (score >= 50) return "D";
        return "E";
    }

    public double getPoint() {
        switch (getLetter()) {
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    public void printGrade() {
        System.out.println("Mahasiswa : " + student.getName() + " (" + student.getId() + ")");
        System.out.println("Mata Kuliah : " + course.getName() + " (" + course.getCode() + ")");
        System.out.println("Nilai : " + score + " | Grade: " + getLetter() +
                " | Point: " + getPoint() +
                " | Status: LULUS ✓");
        System.out.println("--------------------------------------------");
    }
}
