package com.spring.securitytest.ControllerTest;

import com.spring.securitytest.config.AuthRequest;
import com.spring.securitytest.model.Users;
import com.spring.securitytest.controller.AuthController;
import com.spring.securitytest.repo.UserRepo;
import com.spring.securitytest.config.JwtUtils;
import com.spring.securitytest.model.Users;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class AuthControllerTest {
    @Mock
    private UserRepo userRepository;
    @Mock
    private JwtUtils jwtUtil;
    @InjectMocks
    private AuthController authController; // your controller class
    @Test
    void login_success_returnsToken() {
        AuthRequest request = new AuthRequest();
        request.setUsername("admin");
        request.setPassword("admin123");
        Users user = new Users();
        user.setUsername("admin");
        user.setPassword("admin123");
        user.setRole("ROLE_ADMIN");
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(user));
        when(jwtUtil.generateToken("admin", "ROLE_ADMIN")).thenReturn("token123");
        ResponseEntity<?> response = authController.login(request);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof Map);
        Map<?,?> body = (Map<?,?>) response.getBody();
        assertEquals("token123", body.get("token"));
    }
    @Test
    void login_invalidCredentials_returnsUnauthorized() {
        AuthRequest request = new AuthRequest();
        request.setUsername("admin");
        request.setPassword("wrong");
        when(userRepository.findByUsername()).thenReturn(Optional.empty());
        ResponseEntity<?> response = authController.login(request);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals(401, response.getBody());
    }
}





