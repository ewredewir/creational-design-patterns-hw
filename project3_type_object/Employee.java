/**
 * Employee references a Role (Type Object) for shared properties.
 * Each Employee has its own name, id, and performance rating, but
 * delegates baseSalary, department, and permissions to its Role.
 */
public class Employee {
    private String name;
    private int id;
    private double performanceRating; // 1.0 to 5.0
    private Role role; // Type Object — shared across employees with the same role

    public Employee(String name, int id, Role role) {
        this.name = name;
        this.id = id;
        this.role = role;
        this.performanceRating = 3.0; // default
    }

    // Delegated to Role (Type Object)
    public double getBaseSalary()    { return role.getBaseSalary(); }
    public String getDepartment()    { return role.getDepartment(); }
    public String getRoleTitle()     { return role.getTitle(); }

    public boolean hasPermission(String permission) {
        return role.hasPermission(permission);
    }

    // Own properties
    public String getName() { return name; }
    public int getId() { return id; }

    public double getPerformanceRating() { return performanceRating; }
    public void setPerformanceRating(double performanceRating) {
        this.performanceRating = performanceRating;
    }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    // Calculated salary based on role's base + performance bonus
    public double getCalculatedSalary() {
        return role.getBaseSalary() * (1 + (performanceRating - 3.0) * 0.05);
    }

    @Override
    public String toString() {
        return "Employee #" + id + " " + name +
               " [" + role.getTitle() + " | " + role.getDepartment() +
               "] BaseSalary: $" + role.getBaseSalary() +
               ", Rating: " + performanceRating +
               ", EffectiveSalary: $" + String.format("%.2f", getCalculatedSalary());
    }
}
