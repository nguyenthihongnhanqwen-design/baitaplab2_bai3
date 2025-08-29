package iuh.fit.httt;

public class Course {
    private int credit;
    private String department;
    private String id;
    private String title;

    // Constructors

    public Course(String id, String department, int credit, String title) {
        this.id = id;
        this.department = department;
        this.credit = credit;
        this.title =  title;
    }

    // Get
    public int getCredit() {
        return credit;
    }
    public String getDepartment() {
        return department;
    }
    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }

    //Set

    public void setCredit(int credit) {
        if (credit <= 0) throw new IllegalArgumentException("Credit must be greater than 0");
        this.credit = credit;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setId(String id) {
        if (id == null || id.length() < 3)
            throw new IllegalArgumentException("ID must have at least 3 characters");
        if (!id.matches("[a-zA-Z0-9]+"))
            throw new IllegalArgumentException("ID must contain only letters or digits");
        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Title must not be empty");
        this.title = title;
    }
}



