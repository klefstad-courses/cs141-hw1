# CS 141 · hw1

This repository is your workspace for Homework 1. It holds the files you edit and the build,
and nothing else; the assignment itself is the Homework 1 handout on the course site.

## Build and test

```
make                 # compile src/mainClass.java (Java 8) into build/classes
make run             # run it as java mainClass 4 5; make run ARGS="5 5" chooses the arguments
make test            # compile and run your JUnit tests in junit/
make clean           # remove build output
```

## Layout

- `src/mainClass.java` – your program: every class in one file, in the default package (graded)
- `junit/StudentTests.java` – your JUnit 5 tests
- `Makefile` – the build; `javac --release 8 -d build/classes src/mainClass.java` does what `make` does

## Submit

Commit and push your work to this repository, then submit it on Gradescope. Gradescope reads
what is pushed to GitHub, not what is on Openlab.
