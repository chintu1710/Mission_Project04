package in.co.rays.proj04test;

import java.util.Objects;

public final class TestSupport {
    private TestSupport() { }

    public static void equal(Object expected, Object actual, String check) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(check + " expected <" + expected + "> but was <" + actual + ">");
        }
    }

    public static void instanceOf(Class<?> expectedType, Object actual, String check) {
        if (!expectedType.isInstance(actual)) {
            throw new AssertionError(check + " expected " + expectedType.getName() + " but was " + actual);
        }
    }

    public static void contains(String fragment, String actual, String check) {
        if (actual == null || !actual.contains(fragment)) {
            throw new AssertionError(check + " expected text containing <" + fragment + "> but was <" + actual + ">");
        }
    }

    public static void passed(String testName) {
        System.out.println(testName + " PASS");
    }
}
