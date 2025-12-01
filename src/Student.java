import java.util.ArrayList;

    public class Student {
        private String NIM, name, major;
        private int year;
        private ArrayList<Grade> grades = new ArrayList<>();

        public Student(String id, String name, String major, int year) {
            this.NIM = NIM;
            this.name = name;
            this.major = major;
            this.year = year;
        }

        public void addGrade(Grade grade) {
            grades.add(grade);
        }

        public double calculateGPA() {
            if (grades.size() == 0) return 0;
            double total = 0;
            for (Grade g : grades) total += g.getPoint();
            return Math.round((total / grades.size()) * 100) / 100.0;
        }

        public String getStudentStatus() {
            double gpa = calculateGPA();
            if (gpa >= 3.5) return "Cumlaude";
            else if (gpa >= 3.0) return "Sangat Memuaskan";
            else if (gpa >= 2.5) return "Memuaskan";
            else if (gpa < 2.5) return "Perlu Peningkatan";
            return "Gagal";
        }

        public int studyDuration() {
            return 2025 - year;
        }

        public String getId() { return NIM; }
        public String getName() { return name; }

        public void printInfo() {
            System.out.println("[" + NIM + "] " + name);
            System.out.println("Jurusan       : " + major);
            System.out.println("Tahun Masuk   : " + year);
            System.out.println("GPA           : " + calculateGPA());
            System.out.println("Status        : " + getStudentStatus());
            System.out.println("Lama Kuliah   : " + studyDuration() + " tahun");
            System.out.println("--------------------------------------------");
        }
    }
