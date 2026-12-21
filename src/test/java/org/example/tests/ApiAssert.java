package org.example.tests;

import org.testng.Assert;

public final class ApiAssert {
    private ApiAssert() {}

    public static void assertEquals(String label, Object actual, Object expected) {
        try {
            Assert.assertEquals(actual, expected);
            System.out.println("[ASSERT] " + label + " -> OK (expected: " + expected + ", actual: " + actual + ")");
        } catch (AssertionError e) {
            System.out.println("[ASSERT] " + label + " -> FAILED (expected: " + expected + ", actual: " + actual + ")");
            throw e;
        }
    }

    public static void assertContains(String label, String actual, String expectedSubstr) {
        boolean matched = actual != null && actual.contains(expectedSubstr);
        try {
            Assert.assertTrue(matched, "Expected '" + actual + "' to contain '" + expectedSubstr + "'");
            System.out.println("[ASSERT] " + label + " -> OK (actual: " + actual + ")");
        } catch (AssertionError e) {
            System.out.println("[ASSERT] " + label + " -> FAILED (expected contains: " + expectedSubstr + ", actual: " + actual + ")");
            throw e;
        }
    }

    public static void assertTrue(String label, boolean condition, String detail) {
        try {
            Assert.assertTrue(condition, detail);
            System.out.println("[ASSERT] " + label + " -> OK (" + detail + ")");
        } catch (AssertionError e) {
            System.out.println("[ASSERT] " + label + " -> FAILED (" + detail + ")");
            throw e;
        }
    }
}
