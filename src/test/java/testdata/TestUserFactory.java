package testdata;

import java.util.UUID;

public class TestUserFactory {
        public static TestUser validUser() {
            String email = "user_" + UUID.randomUUID() + "@test.ru";
            String password = "123456";
            String name = "User";
            return new TestUser(email, password, name);
        }

        public static TestUser userWithShortPassword() {
            String email = "user_" + UUID.randomUUID() + "@test.ru";
            String password = "12345";
            String name = "User";
            return new TestUser(email, password, name);
        }
    }
