package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private int marks;
    private String coursePref;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public String getCoursePref() { return coursePref; }
    public void setCoursePref(String coursePref) {
        this.coursePref = coursePref;
    }
}
