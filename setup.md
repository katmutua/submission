#### Setup

##### Prerequisites

- Kotlin 2.3.10 targeting JVM 17
- Apache Maven 3.9+
- kotlin.test for test annotations and assertions

### File structure split

This repository contains two submissions `code-review` and `hierachy-data-struture` as seen in
the tree structure below

```bash
» tree -L 1 
                                                                                                                 
  ├── code-review
  ├── docs.md
  ├── hierachy-data-structure
  ├── setup.md
  └── target
```

##### Running the hierarchy data structure exercise

Note: Ensure you have JDK 17 or higher installed and Maven.

1. From the repository root navigate to the `hierachy-data-struture` folder

```bash
    cd hierachy-data-struture
```

2. Build the project and run all the tests
    ```
        mvn test 
    ```

Maven will download all the dependencies, compiles the Kotlin code and runs both test classes using JUnit 5.


   


