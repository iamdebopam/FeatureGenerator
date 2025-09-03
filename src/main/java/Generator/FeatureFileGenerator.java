package Generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FeatureFileGenerator {

    public static void generateFeatureFile(String baseDir, String featureName, String scenario, String steps) throws IOException {
        String featureContent = "Feature: " + featureName + "\n" +
                "  Scenario: " + scenario + "\n" +
                "    " + steps.replace("\n", "\n    ");
        Files.writeString(Paths.get(baseDir, "src/test/resources/features", featureName + ".feature"), featureContent);
    }
}