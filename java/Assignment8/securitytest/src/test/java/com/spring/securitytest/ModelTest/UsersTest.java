package com.spring.securitytest.ModelTest;

import com.spring.securitytest.model.Users;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class UsersTest {
    @Test
    void testNoArgsConstructorAndSetters() {
        Users user = new Users();
        user.setUsername("admin");
        user.setPassword("admin123");
        user.setRole("ROLE_ADMIN");
        assertEquals("admin", user.getUsername());
        assertEquals("admin123", user.getPassword());
        assertEquals("ROLE_ADMIN", user.getRole());
    }
    @Test
    void testAllArgsConstructor() {
        Users user = new Users("admin", "admin123", "ROLE_ADMIN");
        assertEquals("admin", user.getUsername());
        assertEquals("admin123", user.getPassword());
        assertEquals("ROLE_ADMIN", user.getRole());
    }
    @Test
    void testUsernameGetterSetter() {
        Users user = new Users();
        user.setUsername("john");
        assertEquals("john", user.getUsername());
    }
    @Test
    void testPasswordGetterSetter() {
        Users user = new Users();
        user.setPassword("pass123");
        assertEquals("pass123", user.getPassword());
    }
    @Test
    void testRoleGetterSetter() {
        Users user = new Users();
        user.setRole("USER");
        assertEquals("USER", user.getRole());
    }
}
