package test.model;

import org.junit.Test;
import static org.junit.Assert.*;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest {

    // Test case: TestDateComparison_WhenDateD1IsAfterD2_ReturnTrue
    @Test
    public void TestDateComparison_WhenDateD1IsAfterD2_ReturnTrue() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date d1 = sdf.parse("2025-12-01");
            Date d2 = sdf.parse("2025-11-01");

            // Check if d1 is after d2
            boolean result = d1.after(d2);

            if (result) {
                System.out.println("✅ Test Passed: Date " + sdf.format(d1) + " is after " + sdf.format(d2));
            } else {
                System.out.println("❌ Test Failed: Expected " + sdf.format(d1) + " to be after " + sdf.format(d2));
            }

            assertTrue("Date d1 should be after d2", result);
        } catch (Exception e) {
            System.out.println("❌ Test Failed: Exception occurred while parsing dates: " + e.getMessage());
            fail("Exception occurred while parsing dates: " + e.getMessage());
        }
    }

    // Test case: TestDateComparison_WhenDateD1IsBeforeD2_ReturnFalse
    @Test
    public void TestDateComparison_WhenDateD1IsBeforeD2_ReturnFalse() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date d1 = sdf.parse("2025-10-01");
            Date d2 = sdf.parse("2025-11-01");

            // Check if d1 is before d2
            boolean result = d1.before(d2);

            if (result) {
                System.out.println("✅ Test Passed: Date " + sdf.format(d1) + " is before " + sdf.format(d2));
            } else {
                System.out.println("❌ Test Failed: Expected " + sdf.format(d1) + " to be before " + sdf.format(d2));
            }

            assertTrue("Date d1 should be before d2", result);
        } catch (Exception e) {
            System.out.println("❌ Test Failed: Exception occurred while parsing dates: " + e.getMessage());
            fail("Exception occurred while parsing dates: " + e.getMessage());
        }
    }
}
