# Source layout

Import the root pom.xml in Eclipse as an existing Maven project. The application source, tests, configuration and build settings are unchanged. Maven regenerates target/ during a build.

## Service variants

The active [AppServiceImpl](../src/main/java/br/com/example/davidarchanjo/service/impl/AppServiceImpl.java) uses constructor injection and returns an empty Optional for missing records on lookup and update. The controller maps empty results to HTTP 404.

The [alternate implementation](AppServiceImpl.alternate.java.txt) came from the outer impl directory outside the Maven source tree. It throws AppNotFoundException for missing records and declares a transaction on update. This copy is preserved for comparison only. Compiling both would define the same class twice.

## Verification

Run mvn -version, then mvn clean test from the directory containing pom.xml. If the tests pass, run mvn spring-boot:run. The Java 24 target and older Lombok and Spring Boot versions still need a compatibility check. The [bundled sample walkthrough](original-walkthrough.md) describes the original example. Use the root README for current paths.
