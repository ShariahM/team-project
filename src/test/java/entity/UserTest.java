package entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/** User and UserFactory have no behaviour yet, so this only checks they can be created. */
class UserTest {

    @Test
    void userAndFactoryCanBeCreated() {
        assertNotNull(new User());
        assertNotNull(new UserFactory());
    }
}
