package Generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class PomGenerator {

    public static void generatePomFile(String baseDir) throws IOException {
        String pomContent = """
            <project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                     xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
                <modelVersion>4.0.0</modelVersion>
                <groupId>com.example</groupId>
                <artifactId>selenium-cucumber-framework</artifactId>
                <version>1.0-SNAPSHOT</version>
                <dependencies>
                    <dependency>
                        <groupId>org.seleniumhq.selenium</groupId>
                        <artifactId>selenium-java</artifactId>
                        <version>4.12.0</version>
                    </dependency>
                    <dependency>
                        <groupId>io.cucumber</groupId>
                        <artifactId>cucumber-java</artifactId>
                        <version>7.14.0</version>
                    </dependency>
                    <dependency>
                        <groupId>io.cucumber</groupId>
                        <artifactId>cucumber-testng</artifactId>
                        <version>7.14.0</version>
                    </dependency>
                </dependencies>
            </project>
            """;
        Files.writeString(Paths.get(baseDir, "pom.xml"), pomContent);
    }
}

//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.util.List;
//
//public class Generator.PomGenerator {
//
//    public static void generatePomFile(String baseDir, List<Gui.Dependency> dependencies) throws IOException {
//        StringBuilder dependencyBlock = new StringBuilder();
//        for (Gui.Dependency dependency : dependencies) {
//            String[] parts = dependency.getName().split(":");
//            dependencyBlock.append(String.format("""
//                <dependency>
//                    <groupId>%s</groupId>
//                    <artifactId>%s</artifactId>
//                    <version>%s</version>
//                </dependency>
//                """, parts[0], parts[1], parts[2]));
//        }
//
//        String pomContent = String.format("""
//            <project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
//                     xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
//                <modelVersion>4.0.0</modelVersion>
//                <groupId>com.example</groupId>
//                <artifactId>selenium-cucumber-framework</artifactId>
//                <version>1.0-SNAPSHOT</version>
//                <dependencies>
//                    %s
//                </dependencies>
//            </project>
//            """, dependencyBlock);
//
//        Files.writeString(Paths.get(baseDir, "pom.xml"), pomContent);
//    }
//}