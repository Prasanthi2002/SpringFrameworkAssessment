package firstspring;

public class Learner {
    private int id;
    private String name;
    private int marks;

    // Constructors
    public Learner() {}
    public Learner(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
}