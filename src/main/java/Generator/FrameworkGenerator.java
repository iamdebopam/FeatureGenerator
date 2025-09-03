package Generator;

import org.apache.poi.ss.usermodel.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FrameworkGenerator {

    public static void main(String[] args) throws Exception {
        String excelPath = "src/main/resources/feature.xlsx";
        String baseDir = "generated-framework";

        // Load properties
        Properties properties = new Properties();
        try (InputStream input = new FileInputStream("src/main/resources/config.properties")) {
            properties.load(input);
        }

        String packageName = properties.getProperty("packageName");
        String featuresPath = properties.getProperty("featuresPath");
        String gluePath = properties.getProperty("gluePath");

        // Read Excel file
        FileInputStream fis = new FileInputStream(excelPath);
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);

        // Create base directory
        Files.createDirectories(Paths.get(baseDir, featuresPath));
        Files.createDirectories(Paths.get(baseDir, "src/test/java", gluePath.replace('.', '/')));
        Files.createDirectories(Paths.get(baseDir, "src/test/java", packageName.replace('.', '/')));

        // Generate POM.xml
        PomGenerator.generatePomFile(baseDir);
        //Generator.PomGenerator.generatePomFile(baseDir, new ArrayList<>());

        // Generate feature files, step definitions, and TestRunner
        for (int i = 1; i <= sheet.getLastRowNum(); i++) { // Start from row 1 to skip the header
            Row row = sheet.getRow(i);
            if (row == null) continue; // Skip empty rows

            String featureName = row.getCell(0).getStringCellValue();
            String scenario = row.getCell(1).getStringCellValue();
            String steps = row.getCell(2).getStringCellValue();

            FeatureFileGenerator.generateFeatureFile(baseDir, featureName, scenario, steps);
            StepDefinitionGenerator.generateStepDefinition(baseDir, featureName, steps);
        }

        TestRunnerGenerator.generateTestRunner(
                baseDir,
                packageName,
                featuresPath,
                gluePath,
                List.of("pretty", "html:target/cucumber-reports.html"),
                true
        );

        Map<String, String> config = Map.of(
                "browserType", "chrome",
                "driverPath", "path/to/chromedriver"
        );
        DriverManagerGenerator.generateDriverManager(baseDir, config);

        workbook.close();
        System.out.println("Framework generated successfully!");
    }
}