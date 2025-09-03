package Generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class DriverManagerGenerator {

    public static void generateDriverManager(String baseDir, Map<String, String> config) throws IOException {
        String driverManagerTemplate = """
            package utils;

            import org.openqa.selenium.WebDriver;
            import org.openqa.selenium.chrome.ChromeDriver;
            import org.openqa.selenium.firefox.FirefoxDriver;

            public class DriverManager {
                private static WebDriver driver;

                private DriverManager() {
                    // Private constructor to prevent instantiation
                }

                public static WebDriver getDriver() {
                    if (driver == null) {
                        switch ("%s") {
                            case "chrome":
                                System.setProperty("webdriver.chrome.driver", "%s");
                                driver = new ChromeDriver();
                                break;
                            case "firefox":
                                System.setProperty("webdriver.gecko.driver", "%s");
                                driver = new FirefoxDriver();
                                break;
                            default:
                                throw new IllegalArgumentException("Unsupported browser type: %s");
                        }
                    }
                    return driver;
                }

                public static void quitDriver() {
                    if (driver != null) {
                        driver.quit();
                        driver = null;
                    }
                }
            }
            """;

        String browserType = config.getOrDefault("browserType", "chrome");
        String driverPath = config.getOrDefault("driverPath", "path/to/driver");

        String driverManagerCode = String.format(driverManagerTemplate, browserType, driverPath, driverPath, browserType);

        Path driverManagerPath = Path.of(baseDir, "src/test/java/utils/DriverManager.java");
        Files.createDirectories(driverManagerPath.getParent());
        Files.writeString(driverManagerPath, driverManagerCode);
    }
}