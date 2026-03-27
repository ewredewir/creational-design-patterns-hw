/**
 * DRIVER: Demonstrates Type Object Pattern with Employee Roles.
 * Role is the type object — shared properties are defined once in the Role,
 * and each Employee delegates to its Role for those properties.
 * Changing a Role's salary/permissions affects ALL employees with that role.
 */
public class EmployeeDemo {

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println(" TYPE OBJECT PATTERN: Employee Role System Demo");
        System.out.println("============================================================\n");

        // --- Create Roles (Type Objects) ---
        Role manager = new Role("Manager", 90000, "Management");
        manager.addPermission("APPROVE_BUDGET");
        manager.addPermission("HIRE_EMPLOYEE");
        manager.addPermission("VIEW_REPORTS");

        Role developer = new Role("Developer", 75000, "Engineering");
        developer.addPermission("WRITE_CODE");
        developer.addPermission("DEPLOY_APP");
        developer.addPermission("VIEW_REPORTS");

        Role designer = new Role("Designer", 70000, "Creative");
        designer.addPermission("EDIT_DESIGNS");
        designer.addPermission("VIEW_REPORTS");

        // Register roles
        RoleRegistry registry = new RoleRegistry();
        registry.registerRole(manager);
        registry.registerRole(developer);
        registry.registerRole(designer);

        registry.listRoles();

        // --- Create Employees referencing Roles ---
        System.out.println("\n>>> Creating Employees <<<");
        Employee alice = new Employee("Alice", 1001, manager);
        alice.setPerformanceRating(4.5);

        Employee bob = new Employee("Bob", 1002, developer);
        bob.setPerformanceRating(4.0);

        Employee carol = new Employee("Carol", 1003, developer);
        carol.setPerformanceRating(3.5);

        Employee david = new Employee("David", 1004, designer);
        david.setPerformanceRating(3.0);

        Employee eve = new Employee("Eve", 1005, developer);
        eve.setPerformanceRating(2.5);

        Employee[] employees = { alice, bob, carol, david, eve };

        for (Employee emp : employees) {
            System.out.println("  " + emp);
        }

        // --- Demonstrate delegation to Type Object ---
        System.out.println("\n>>> Permission checks (delegated to Role) <<<");
        System.out.println("Alice (Manager) can APPROVE_BUDGET? " + alice.hasPermission("APPROVE_BUDGET"));
        System.out.println("Bob (Developer) can APPROVE_BUDGET? " + bob.hasPermission("APPROVE_BUDGET"));
        System.out.println("Bob (Developer) can WRITE_CODE?     " + bob.hasPermission("WRITE_CODE"));
        System.out.println("David (Designer) can EDIT_DESIGNS?  " + david.hasPermission("EDIT_DESIGNS"));
        System.out.println("David (Designer) can DEPLOY_APP?    " + david.hasPermission("DEPLOY_APP"));

        // --- KEY DEMO: Changing Role affects ALL employees with that role ---
        System.out.println("\n>>> Changing Developer base salary from $75000 to $82000 <<<");
        System.out.println("BEFORE:");
        System.out.println("  Bob   (Developer): $" + bob.getBaseSalary());
        System.out.println("  Carol (Developer): $" + carol.getBaseSalary());
        System.out.println("  Eve   (Developer): $" + eve.getBaseSalary());

        developer.setBaseSalary(82000); // Change the TYPE OBJECT — affects all developers

        System.out.println("AFTER (all developers updated automatically):");
        System.out.println("  Bob   (Developer): $" + bob.getBaseSalary());
        System.out.println("  Carol (Developer): $" + carol.getBaseSalary());
        System.out.println("  Eve   (Developer): $" + eve.getBaseSalary());

        // --- Demonstrate adding permission to a role ---
        System.out.println("\n>>> Adding CODE_REVIEW permission to Developer role <<<");
        System.out.println("Bob can CODE_REVIEW before? " + bob.hasPermission("CODE_REVIEW"));
        developer.addPermission("CODE_REVIEW");
        System.out.println("Bob can CODE_REVIEW after?  " + bob.hasPermission("CODE_REVIEW"));
        System.out.println("Carol can CODE_REVIEW after? " + carol.hasPermission("CODE_REVIEW"));

        // Final state
        System.out.println("\n>>> Final Employee State <<<");
        for (Employee emp : employees) {
            System.out.println("  " + emp);
        }

        System.out.println("\n============================================================");
        System.out.println(" SUMMARY:");
        System.out.println("  - Role is the TYPE OBJECT (shared properties)");
        System.out.println("  - Employee delegates to its Role for salary, dept, perms");
        System.out.println("  - Changing a Role instantly affects all its Employees");
        System.out.println("  - No subclassing needed — new roles via new Role objects");
        System.out.println("============================================================");
    }
}
