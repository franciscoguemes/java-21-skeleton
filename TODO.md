TODO
==================================================
- [ ] Documentation
  - [ ] `Readme.md` file
    - [ ] Description of the project
    - [ ] Why to use this project --> Explain the features (mvn config, logging, properties)
    - [ ] Explain how to checkout from git
    - [ ] First steps (what to remove/replace)
    - [ ] How to update the new project to gitlab
    - [ ] How to configure the new project with IntelliJ
      - [ ] How to import the project
      - [ ] Run/debug
    - [ ] How to see the documentation generated with Maven sites
      - `mvn site` --> `./target/site`
  - [ ] Documentation in Maven sites 
    - [ ] How to execute the app:
      - [ ] With Maven:
        - [ ] Document how to use profiles
          - [x] Find how to use the right profile for execution instead of specifying JVM options
            - Using `exec:java` you are running the application in the same JVM instance as Maven is running. This means that the
              JVM has been initialized already, therefore you can pass JVM arguments but if they are relative to the initialization
              of the JVM (memory management, etc) they will not have any effect since the JVM was already initialized by maven.
              In my case I am passing some JVM arguments that are application specific (`System.getProperty`) so it works fine.
              This is the way I pass the arguments: https://www.mojohaus.org/exec-maven-plugin/examples/example-java-project-properties.html
              This is the way I can execute the application: 
              `mvn clean install -Pstaging; mvn exec:java -Pstaging`
              When using `exec:java` the runnable class works fine because it is hardcoded in the `*.jar` manifest during
               build time (so it really does not matter with which profile you build the application unless you execute it using plain java `java -jar`). 
              The problem is the `env` variable, that is a `System.getProperty` that has to be passed to the JVM during runtime. This was causing
              the issue with the maven plugin.
            - On the other hand side, it would be also possible executing the application with `exec:exec`. In this case, the plugin will
              launch the Java application as an independent executable and the OS will initialize a new JVM and it would not be any issue
              passing any argument to the JVM (including arguments related to the initialization of the JVM). But using `exec:exec`:
              `mvn clean install -Pstaging; mvn exec:exec -Pstaging` 
              requires a plugin configuration that is incompatible with the configuration of `exec:java`, so you can not use both options at 
              the same time. You can find both options in the `pom.xml` so you can choose which one do you prefer.
              You can find an explanation of this caveat with the maven-exec-plugin [here](https://stackoverflow.com/questions/15013651/using-maven-execexec-with-arguments )
            - 
        - [ ] Document how to handle/configure multiple executable classes in the project
          - [x] Find how to pass the right executable class --> Using `-DmainClass=com.franciscoguemes.skeleton.App`
            - `mvn clean install; mvn exec:java -Devn=local`
            - `mvn clean install; mvn exec:java -Denv=staging -DmainClass=com.franciscoguemes.skeleton.AppSwing`
            - `mvn clean install; mvn exec:java -Denv=production`
      - [ ] With Java (vanilla):
        - [ ] Document how to handle/configure multiple executable classes in the project
        - [x] Find how to handle/configure multiple executable classes in the project
          - `java -jar`: You can specify the environment but not the `mainClass`, because the `mainClass` is hardcoded in the manifest file at build time.
            - `java -Denv=local -jar ./target/java-8-archetype-project-1.0-SNAPSHOT.jar` (No need to specify the environment)
            - `java -Denv=staging -jar ./target/java-8-archetype-project-1.0-SNAPSHOT.jar`
            - `java -Denv=production -jar ./target/java-8-archetype-project-1.0-SNAPSHOT.jar`
          - `java -cp` : This is the most flexible option, you can specify both (`env` and `mainClass`) because you are using the `*.jar` as dependency in the classpath, not as runnable artifact.
            - `java -cp ./target/java-8-archetype-project-1.0-SNAPSHOT.jar com.franciscoguemes.skeleton.App` (Even though `App` is the default executable, you need to specify one executable) 
            - `java -cp ./target/java-8-archetype-project-1.0-SNAPSHOT.jar com.franciscoguemes.skeleton.AppSwing` (Specify the main method at runtime)
            - `java -Denv=staging -cp ./target/java-8-archetype-project-1.0-SNAPSHOT.jar com.franciscoguemes.skeleton.AppSwing` (Specify the main method and environment at runtime)
    - [ ] How to configure the new project with IntelliJ (to run/debug)
      - [ ] As Application configuration
      - [ ] As Maven configuration

- [ ] Command line / bash script
    - [ ] Execute project using `*.jar` file
    - [ ] Execute project using multiple profiles

- [x] Maven setup
  - [ ] Maven javadoc plugin
    - [x] Generate javadoc --> `mvn javadoc:javadoc`. To see the generated javadoc, you can open the `target/site/apidocs/index.html` file in your browser.
    - [ ] Generate javadoc jar file
    - [ ] Include javadoc in the `*.jar` file
  - [x] Generate executable `*.jar` file --> https://stackoverflow.com/questions/73838150/maven-shade-plugin-has-detected-that-some-class-files-are-present-in-two-or-more
    - [x] Contains all the dependencies
    - [x] Contains manifest
  - [x] Multiple profiles --> multiple properties files
  - [x] Execute project using Maven `mvn exec:java` setting a profile
  - [x] Include source code / javadoc in the `*.jar` file  - [x] Configure JUnit 5
  - [x] Generate Coverage reports with Jacoco
        `mvn test` --> coverage reports in `target/site/jacoco/index.html` 
  - [x] Maven sites plugin (documentation about the project) --> Explain the features of the project, what is included in the version
    - [x] Include Jacoco reports in the site
  - [x] Maven check-style plugin ? https://aru-sha4.medium.com/java-check-style-and-formatting-using-maven-a1a1b4e6e10a
  - [x] Maven code-formatting plugin ? https://aru-sha4.medium.com/java-check-style-and-formatting-using-maven-a1a1b4e6e10a
      The [googleformatter-maven-plugin exposed this article in Medium](https://aru-sha4.medium.com/java-check-style-and-formatting-using-maven-a1a1b4e6e10a)
      which is [googleformatter-maven-plugin](https://github.com/talios/googleformatter-maven-plugin) formats the code exactly as the 
      [IDEA Google Java formatting plugin](https://plugins.jetbrains.com/plugin/8527-google-java-format). Both generate the exact same formatting.
      The main difference between the two are the following:
      - googleformatter-maven-plugin is executed at compile time (`mvn compile`) and it automatically formats the code every time you build the 
        project. You can not disable it (unless you modify the `pom.xml` file and comment/delete the plugin)
      - IDEA google-java-format requires some configuration right after installation and before restart the IDE (see the [official documentation](google-java-format))
        once it is installed it is disabled by default, you can see how to activate it in the [official documentation](https://github.com/google/google-java-format/blob/master/README.md#intellij-android-studio-and-other-jetbrains-ides)
        Finally and most important, it is used under request by the user, so if the user do not reformat the code using the plugin (`Ctrl`+`Alt`+`L`) 
        the plugin will do nothing. Alternatively you can choose to [reformat the entire module/directory all at once](https://www.jetbrains.com/help/idea/reformat-and-rearrange-code.html#reformat_module_directory)
        As a side note, I would like to highlight that the IDEA google-java-format plugin can be [used as a standalone tool from the command line](https://github.com/google/google-java-format?tab=readme-ov-file#from-the-command-line)
        to format code, it can be used even as a library (in case you generate some software that generates Java code as output)
  - [x] Add Lombok
      Added Lombok latest version (at this moment) `1.18.36`. 
      - If you want to use Lombok in the project, the project is ready to go with it.
        The only changes that you need to do is to remove the explicit `Logger` instantiations and add the `@Slf4j` annotation over the class. The rest will continue working the same.
      - If you do **not** want to use Lombok at all in the project just go to the `pom.xml` file and remove the dependency. The project will continue working exactly the same.
  - [x] Troubleshooting Maven setup
    - `mvn validate -Pstaging`
    - `mvn help:active-profiles -Pstaging` 
    - `mvn help:effective-pom -Pstaging > effective-pom.xml`
    - `mvn clean install -Pstaging -X > output.xml`

- [x] Java
 - [x] Logging configured (out of the box)
 - [x] Multiple execution points
 - [x] HelloWorld swing 
 - [x] Example of a test

- [ ] Java 21 Features Implementation
  - [ ] Implement Pattern Matching for switch examples
  - [ ] Add Record Pattern examples
  - [ ] Demonstrate String Templates (Preview)
  - [ ] Showcase Virtual Threads usage
  - [ ] Add Structured Concurrency examples
  - [ ] Use Sequenced Collections
  - [ ] Demonstrate Foreign Function & Memory API (Preview)
  - [ ] Add examples of Unnamed Patterns and Variables
  - [ ] Show Unnamed Classes and Instance Main Methods (Preview)

---

- [ ] Docker
 - [ ] Create a docker file to run it in docker (at least the CLI)
   - [ ] With Java8 image (Alpine docker image)
   - [ ] With custom minimal JVM
 - [ ] Create an image
 - [ ] Publish the image

- [ ] Deployment
  - [ ] K8s / Minikube
  - [ ] Heroku

- [ ] Distribution ???
 - [ ] AppImage
 - [ ] FlatPack
 - [ ] Snap
 - [ ] apt package