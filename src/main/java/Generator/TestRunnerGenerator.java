package Generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class TestRunnerGenerator {

    public static void generateTestRunner(String baseDir, String packageName, String featuresPath, String gluePath, List<String> plugins, boolean monochrome) throws IOException {
        String pluginString = String.join("\", \"", plugins);

        String runnerContent = String.format("""
        package %s;

        import io.cucumber.testng.AbstractTestNGCucumberTests;
        import io.cucumber.testng.CucumberOptions;

        @CucumberOptions(
            features = "%s",
            glue = "%s",
            plugin = {"%s"},
            monochrome = %b
        )
        public class TestRunner extends AbstractTestNGCucumberTests {
        }
        """, packageName, featuresPath, gluePath, pluginString, monochrome);

        Files.writeString(Paths.get(baseDir, "src/test/java/" + packageName.replace('.', '/'), "TestRunner.java"), runnerContent);
    }
}