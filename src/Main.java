import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("============================================\n");

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Grade> grades = new ArrayList<>();

        // === Registrasi Mahasiswa ===
        System.out.println("=== REGISTRASI MAHASISWA ===");
        students.add(new Student("STD001", "John Doe", "Teknik Informatika", 2021));
        students.add(new Student("STD002", "Jane Smith", "Sistem Informasi", 2022));
        students.add(new Student("STD003", "Bob Wilson", "Teknik Informatika", 2020));
        students.forEach(s -> System.out.println("✓ Mahasiswa berhasil ditambahkan: " + s.getId() + " - " + s.getName()));
        System.out.println();

        // === Registrasi Course ===
        System.out.println("=== REGISTRASI MATA KULIAH ===");
        courses.add(new Course("CS101", "Pemrograman Dasar", 3, "Pak Budi"));
        courses.add(new Course("CS102", "Struktur Data", 2, "Bu Ani"));
        courses.add(new Course("MTK201", "Kalkulus II", 3, "Pak Joko"));
        courses.add(new Course("ENG101", "English for IT", 2, "Miss Linda"));
        courses.forEach(c -> System.out.println("✓ Mata kuliah berhasil ditambahkan: " + c.getCode() + " - " + c.getName()));
        System.out.println();

        // === Input Nilai ===
        System.out.println("=== INPUT NILAI ===");
        grades.add(new Grade(students.get(0), courses.get(0), 85));
        grades.add(new Grade(students.get(0), courses.get(1), 78));
        grades.add(new Grade(students.get(1), courses.get(0), 92));
        grades.add(new Grade(students.get(1), courses.get(3), 88));
        grades.add(new Grade(students.get(2), courses.get(2), 65));
        grades.add(new Grade(students.get(2), courses.get(0), 70));
        grades.forEach(g -> System.out.println("✓ Nilai berhasil diinput."));
        System.out.println();

        System.out.println("============================================");
        System.out.println("DAFTAR MAHASISWA");
        System.out.println("============================================");
        students.forEach(Student::printInfo);
        System.out.println("Total Mahasiswa: " + students.size() + "\n");

        System.out.println("============================================");
        System.out.println("DAFTAR MATA KULIAH");
        System.out.println("============================================");
        courses.forEach(Course::printInfo);
        System.out.println("Total Mata Kuliah: " + courses.size() + "\n");

        System.out.println("============================================");
        System.out.println("DAFTAR NILAI MAHASISWA");
        System.out.println("============================================");
        grades.forEach(Grade::printGrade);

        System.out.println("============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");

        Student top = students.stream().max((a,b)->Double.compare(a.calculateGPA(), b.calculateGPA())).get();

        System.out.println("Mahasiswa dengan GPA Tertinggi: " + top.getName() + " (" + top.calculateGPA() + ")");
        System.out.println("Total Mahasiswa Terdaftar: " + students.size());
        System.out.println("Total Mata Kuliah Tersedia: " + courses.size());
    }
}
