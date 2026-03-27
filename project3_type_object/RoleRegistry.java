import java.util.HashMap;
import java.util.Map;

/**
 * Manages available roles. Roles can be registered, retrieved, and listed.
 */
public class RoleRegistry {
    private Map<String, Role> roles = new HashMap<>();

    public void registerRole(Role role) {
        roles.put(role.getTitle(), role);
    }

    public Role getRole(String title) {
        Role role = roles.get(title);
        if (role == null) {
            throw new IllegalArgumentException("Role not found: " + title);
        }
        return role;
    }

    public boolean hasRole(String title) {
        return roles.containsKey(title);
    }

    public void listRoles() {
        System.out.println("=== Registered Roles ===");
        for (Role role : roles.values()) {
            System.out.println("  " + role);
        }
    }
}
