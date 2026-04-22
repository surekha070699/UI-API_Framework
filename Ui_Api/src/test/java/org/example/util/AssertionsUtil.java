package org.example.util;
import org.testng.Assert;
import org.springframework.stereotype.Component;

@Component
public class AssertionsUtil {
    public void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    public void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }
    public void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    public void assertNotEquals(Object actual, Object expected, String message) {
        Assert.assertNotEquals(actual, expected, message);
    }

    public void fail(String message) {
        Assert.fail(message);
    }

    public void assertContains(String actual, String expectedSubstring, String message) {
        Assert.assertTrue(actual.contains(expectedSubstring), message);
    }

    public void assertNotContains(String actual, String unexpectedSubstring, String message) {
        Assert.assertFalse(actual.contains(unexpectedSubstring), message);
    }

    public void assertNull(Object object, String message) {
        Assert.assertNull(object, message);
    }

    public void assertNotNull(Object object, String message) {
        Assert.assertNotNull(object, message);
    }

}

