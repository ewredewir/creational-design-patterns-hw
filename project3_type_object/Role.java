import java.util.ArrayList;
import java.util.List;

/**
 * TYPE OBJECT PATTERN: Role acts as the "type object" that defines shared
 * properties for all Employees of that role. Instead of subclassing Employee
 * for each job type, we use a Role object to hold shared behavior/data.
 */
public class Role {
    private String title;
    private double baseSalary;
    private String department;
    private List<String> permissions;

    public Role(String title, double baseSalary, String department) {
        this.title = title;
        this.baseSalary = baseSalary;
        this.department = department;
        this.permissions = new ArrayList<>();
    }

    public void addPermission(String permission) {
        permissions.add(permission);
    }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<String> getPermissions() { return new ArrayList<>(permissions); }

    @Override
    public String toString() {
        return "Role{" + title + ", $" + baseSalary + ", " + department +
               ", permissions=" + permissions + "}";
    }
}
