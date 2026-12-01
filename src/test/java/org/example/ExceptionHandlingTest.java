
package org.example;

import org.example.preprocessing.DataStandardizer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class ExceptionHandlingTest {

    @Autowired
    private DataStandardizer dataStandardizer;

    @Test
    void emptyDataShouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> dataStandardizer.standardize(Collections.emptyList())
        );
    }
}
