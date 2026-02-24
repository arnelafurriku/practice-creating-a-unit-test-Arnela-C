package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsentCodeUtilTest {


    @Test
    void baseCodeFromVersionCode_shouldReturnBaseCode_whenVersionCodeHasDot() {
        ConsentCodeUtil util = new ConsentCodeUtil();

        String result = util.baseCodeFromVersionCode("DOC.3");

        assertEquals("DOC", result, "DOC.3 should become DOC");
    }

    @Test
    void baseCodeFromVersionCode_shouldReturnOriginal_whenNoDotPresent() {
        ConsentCodeUtil util = new ConsentCodeUtil();

        String result = util.baseCodeFromVersionCode("DOC");

        assertEquals("DOC", result, "If no dot exists, it should return the original value");
    }

    @Test
    void baseCodeFromVersionCode_shouldThrow_whenNullOrBlank() {
        ConsentCodeUtil util = new ConsentCodeUtil();

        assertThrows(IllegalArgumentException.class, () -> util.baseCodeFromVersionCode(null));
        assertThrows(IllegalArgumentException.class, () -> util.baseCodeFromVersionCode(""));
        assertThrows(IllegalArgumentException.class, () -> util.baseCodeFromVersionCode("   "));
    }

    @Test
    void baseCodeFromVersionCode_shouldThrow_whenEndsWithDot() {
        ConsentCodeUtil util = new ConsentCodeUtil();

        assertThrows(IllegalArgumentException.class, () -> util.baseCodeFromVersionCode("DOC."));
    }
}