/**
 * Main driver that triggers all three project demos sequentially.
 * Compile: javac -cp .:../project1_factory_prototype:../project2_singleton:../project3_type_object MainDriver.java
 *
 * Easier to run via Docker:
 *   docker run --rm homework1
 */
public class MainDriver {

    public static void main(String[] args) throws Exception {
        String base = System.getProperty("user.dir").replace("/driver", "");

        System.out.println("################################################################");
        System.out.println("#                                                              #");
        System.out.println("#         DESIGN PATTERNS HOMEWORK — ALL PROJECTS DEMO         #");
        System.out.println("#                                                              #");
        System.out.println("################################################################\n");

        // --- Project 1 ---
        System.out.println("================================================================");
        System.out.println(" PROJECT 1: Factory + Prototype + Large Class Refactoring");
        System.out.println("================================================================\n");

        System.out.println("--- 1a) BEFORE Refactoring (Large Class) ---\n");
        runClass(base + "/project1_factory_prototype", "DocumentManagerBefore");

        System.out.println("\n--- 1b) AFTER Refactoring (Factory + Prototype + Store) ---\n");
        runClass(base + "/project1_factory_prototype", "DocumentManagerDriver");

        // --- Project 2 ---
        System.out.println("\n\n================================================================");
        System.out.println(" PROJECT 2: Singleton Pattern");
        System.out.println("================================================================\n");
        runClass(base + "/project2_singleton", "LoggerDemo");

        // --- Project 3 ---
        System.out.println("\n\n================================================================");
        System.out.println(" PROJECT 3: Type Object Pattern");
        System.out.println("================================================================\n");
        runClass(base + "/project3_type_object", "EmployeeDemo");

        System.out.println("\n################################################################");
        System.out.println("#                  ALL DEMOS COMPLETED                         #");
        System.out.println("################################################################");
    }

    /**
     * Runs a Java class in the given directory as a subprocess.
     */
    private static void runClass(String dir, String className) throws Exception {
        ProcessBuilder pb = new ProcessBuilder("java", "-cp", dir, className);
        pb.inheritIO();
        Process process = pb.start();
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            System.err.println("ERROR: " + className + " exited with code " + exitCode);
        }
    }
}
