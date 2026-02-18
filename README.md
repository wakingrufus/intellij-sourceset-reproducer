Run
```bash
./gradlew build
```
and look in `build/libs/srcsetrepro-variant1.jar` to see that the jar contains all classes from the `main` and `variant1` source sets, compiled correctly.

Then open the project in INtellij and open the `Usage1.java` file to see that Intellij does not see the `Shared` class, even though they should be compiled together as part of the same source set.