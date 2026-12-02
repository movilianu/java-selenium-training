# Java Selenium Training

Practice exercises for a software testing course. The examples cover selectors, explicit waits, assertions, browser lifecycle, and a login page object model.

## Run the local exercise

1. Install JDK 21, Apache Maven, and Chrome. Open a terminal in the folder containing `pom.xml`.
2. Run `java -version` and `mvn -version`. Maven should report Java 21. If it reports a different version, point `JAVA_HOME` at the JDK 21 installation.
3. Run `mvn clean test`. The exercises compile and Maven runs `LocalLoginTest`, which uses a local HTML form. The browser runs headlessly and closes after the test. Selenium Manager may need internet access to obtain a matching driver.
4. Expect two passing tests, covering a valid alias and an empty alias.

The older classes under `src/test/java` are retained as course examples. They depend on external sites and can encounter changed selectors. Run them individually only if you are working through the corresponding exercise, for example `mvn "-Dtest=testExerciseEleven" test`.
