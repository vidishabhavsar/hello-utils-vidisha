package com.vidisha.helloutils;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MathUtilsTest {
    @Test void testAverage() {
        assertEquals(2.0, MathUtils.average(1,2,3), 1e-9);
    }
}
