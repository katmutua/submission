#### Assessment 

This repository contains two submissions `code-review` and `hierachy-data-struture` as seen on the tree structure below

```bash 
  ├── README.md
  ├── code-review
  ├── hierachy-data-structure
```

##### Prerequisites
- JDK 17 
- Apache Maven 3.9+
- Kotlin and testing dependencies are managed though maven


##### Running the coding exercise 
1. From the repository root navigate to the `hierachy-data-struture` folder 
```bash
    cd hierachy-data-struture
```
2. Build the project and run all the tests 
    ```
        mvn clean verify 
    ```
   or run this command to display individual test name and execution times
3. ```
        mvn test -Dsurefire.useFile=false -Dsurefire.reportFormat=plain
   ```