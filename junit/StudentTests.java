// Your own JUnit 5 tests. `make test` compiles them against your src/mainClass.java and runs
// them. They are in the default package, like your classes, so they can use Shape, Circle,
// Picture and the rest directly. One example is given; it needs only Picture's constructor and
// totalArea(), which the handout fixes.
// https://junit.org/junit5/docs/current/user-guide/#writing-tests

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentTests {

    @Test
    void emptyPictureHasNoArea() {
        assertEquals(0.0, new Picture().totalArea(), 0.001);
    }

    // ADD YOUR TESTS HERE: for example, each Shape's area() through a Shape reference, and
    // totalArea() of a Picture holding two Shapes. Compare doubles with a tolerance, as above.
}
