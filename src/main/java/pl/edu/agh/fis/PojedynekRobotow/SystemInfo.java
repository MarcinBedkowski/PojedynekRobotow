package pl.edu.agh.fis.PojedynekRobotow;

/**
 * Contains information about Java and JavaFX versions.
 */
public class SystemInfo {

    /**
     * Returns the Java version currently used.
     * @return Java version being used
     */
    public static String javaVersion() {
        return System.getProperty("java.version");
    }

    /**
     * Returns the JavaFX version currently used.
     * @return JavaFX version being used
     */
    public static String javafxVersion() {
        return System.getProperty("javafx.version");
    }

}