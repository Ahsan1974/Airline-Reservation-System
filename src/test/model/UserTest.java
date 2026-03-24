package test.model;

import model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void TestUserProfile_WhenUserIsRegistered_ReturnValidProfile() {
        User user = new User();
        user.setId(1);
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail("john.doe@example.com");

        assertEquals(1, user.getId());
        assertEquals("John", user.getFirstName());
        assertEquals("Doe", user.getLastName());
        assertEquals("john.doe@example.com", user.getEmail());

        System.out.println("✅ Test Passed: Registered user profile contains valid information.");
    }

    @Test
    void TestUserProfile_WhenUserIsNotRegistered_ReturnError() {
        User user = new User();

        assertEquals(0, user.getId());
        assertNull(user.getFirstName());
        assertNull(user.getLastName());
        assertNull(user.getEmail());

        System.out.println("✅ Test Passed: Unregistered user profile is empty as expected.");
    }

    @Test
    void TestUserInformation_WhenUserIsLoggedIn_ReturnValidInfo() {
        User user = new User();
        user.setId(1);
        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("alice.smith@example.com");

        assertNotNull(user);
        assertEquals("Alice", user.getFirstName());
        assertEquals("Smith", user.getLastName());
        assertEquals("alice.smith@example.com", user.getEmail());
        System.out.println("First Name: "+user.getFirstName());
        System.out.println("Second Name: "+user.getLastName());
        System.out.println("Email: "+user.getEmail());

        System.out.println("✅ Test Passed: Logged-in user profile contains correct information.");
    }

    @Test
    void TestUserInformation_WhenUserIsNotLoggedIn_ReturnFalse() {
        User user = new User();

        assertNull(user.getFirstName());
        assertNull(user.getLastName());
        assertNull(user.getEmail());

        System.out.println("✅ Test Passed: Non-logged-in user has no personal details as expected.");
    }

    @Test
    void TestUserProfile_WhenUserIsLoggedIn_ReturnValidInfo() {
        User user = new User();
        user.setId(2);
        user.setFirstName("Bob");
        user.setLastName("Brown");
        user.setEmail("bob.brown@example.com");

        assertNotNull(user);
        assertEquals("Bob", user.getFirstName());
        assertEquals("Brown", user.getLastName());
        assertEquals("bob.brown@example.com", user.getEmail());

        System.out.println("✅ Test Passed: Logged-in user 'Bob' has correct details.");
    }

    @Test
    void TestUserStateAndCity_WhenUserHasAddress_ReturnValidInfo() {
        User user = new User();
        user.setState("California");
        user.setCity("Los Angeles");

        assertEquals("California", user.getState());
        assertEquals("Los Angeles", user.getCity());

        System.out.println("✅ Test Passed: User's state and city match expected values.");
    }

    @Test
    void TestUserPhone_WhenUserHasPhone_ReturnValidPhoneNumber() {
        User user = new User();
        user.setPhoneNum("1234567890");

        assertEquals("1234567890", user.getPhoneNum());

        System.out.println("✅ Test Passed: User's phone number is stored correctly.");
    }
}
