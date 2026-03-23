package object.coreyscott;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void constructorSetsFieldsCorrectly() {
        Person person = new Person("Corey", "Scott", 25,
                "corey@email.com", "123-456-7890");

        assertEquals("Corey", person.getFirstName());
        assertEquals("Scott", person.getLastName());
        assertEquals(25, person.getAge());
        assertEquals("corey@email.com", person.getEmail());
        assertEquals("123-456-7890", person.getPhoneNumber());
    }

    @Test
    void constructorThrowsExceptionForNegativeAge() {
        assertThrows(IllegalArgumentException.class, () ->
                new Person("Corey", "Scott", -1,
                        "corey@email.com", "123-456-7890"));
    }

    @Test
    void setAgeUpdatesCorrectly() {
        Person person = new Person("Corey", "Scott", 20,
                "corey@email.com", "123-456-7890");

        person.setAge(30);

        assertEquals(30, person.getAge());
    }

    @Test
    void setAgeThrowsExceptionForNegativeAge() {
        Person person = new Person("Corey", "Scott", 20,
                "corey@email.com", "123-456-7890");

        assertThrows(IllegalArgumentException.class, () -> person.setAge(-5));
    }

    @Test
    void settersUpdateFieldsCorrectly() {
        Person person = new Person("Corey", "Scott", 25,
                "corey@email.com", "123-456-7890");

        person.setFirstName("John");
        person.setLastName("Doe");
        person.setEmail("john@email.com");
        person.setPhoneNumber("999-999-9999");

        assertEquals("John", person.getFirstName());
        assertEquals("Doe", person.getLastName());
        assertEquals("john@email.com", person.getEmail());
        assertEquals("999-999-9999", person.getPhoneNumber());
    }

    @Test
    void getFullNameReturnsCorrectFormat() {
        Person person = new Person("Corey", "Scott", 25,
                "corey@email.com", "123-456-7890");

        assertEquals("Corey Scott", person.getFullName());
    }

    @Test
    void isAdultReturnsTrueWhen18OrOlder() {
        Person person = new Person("Corey", "Scott", 18,
                "corey@email.com", "123-456-7890");

        assertTrue(person.isAdult());
    }

    @Test
    void isAdultReturnsFalseWhenUnder18() {
        Person person = new Person("Corey", "Scott", 17,
                "corey@email.com", "123-456-7890");

        assertFalse(person.isAdult());
    }
}