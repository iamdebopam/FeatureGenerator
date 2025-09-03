package Generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class StepDefinitionGenerator {

    public static void generateStepDefinition(String baseDir, String featureName, String steps) throws IOException {
        StringBuilder stepDefContent = new StringBuilder();
        stepDefContent.append("""
        package stepDefinitions;

        import io.cucumber.java.en.*;

        public class """ + featureName + """
        Steps {
        """);

        // Split steps into lines and generate methods dynamically
        String[] stepLines = steps.split("\n");
        for (String step : stepLines) {
            if (step.startsWith("Given")) {
                stepDefContent.append(generateStepMethod("Given", step));
            } else if (step.startsWith("When")) {
                stepDefContent.append(generateStepMethod("When", step));
            } else if (step.startsWith("Then")) {
                stepDefContent.append(generateStepMethod("Then", step));
            } else if (step.startsWith("And")) {
                stepDefContent.append(generateStepMethod("And", step));
            } else if (step.startsWith("But")) {
                stepDefContent.append(generateStepMethod("But", step));
            }
        }

        stepDefContent.append("}\n");

        Files.writeString(Paths.get(baseDir, "src/test/java/stepDefinitions", featureName + "Steps.java"), stepDefContent.toString());
    }

    private static String generateStepMethod(String annotation, String step) {
        return String.format("""
                @%s("%s")
                public void %s() {
                    // Implement step
                }

            """, annotation, step, toMethodName(step));
    }

    private static String toMethodName(String step) {
        // Convert step text to a valid Java method name
        return step.replaceAll("[^a-zA-Z0-9]", "_").toLowerCase();
    }
}