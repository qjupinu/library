package ro.ctamas.biblioteca.model;

public class Student extends User {
    private String group;

    public Student(int id, String name, String group) {
        super(id, name);
        this.group = group;
    }

    public String getGroup() {
        return group;
    }
}