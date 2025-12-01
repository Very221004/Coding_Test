public class Course {
    private String code, name, lecturer;
    private int credits;

    public Course(String code, String name, int credits, String lecturer) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.lecturer = lecturer;
    }

    public boolean isHeavyCourse() {
        return credits >= 3;
    }

    public String getCode() { return code; }
    public String getName() { return name; }

    public void printInfo() {
        System.out.println("[" + code + "] " + name + " (" + credits + " SKS) - " + lecturer +
                (isHeavyCourse() ? " **HEAVY COURSE**" : ""));
    }
}