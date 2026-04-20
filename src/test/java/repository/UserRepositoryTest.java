package repository;

import base.DbBaseTest;
import com.example.models.User;
import com.example.repository.UserRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class UserRepositoryTest extends DbBaseTest {

    private UserRepositoryImpl userRepository;

    @BeforeEach
    public void init() {
        userRepository = new UserRepositoryImpl(connection);
    }

    @Test
    public void testSaveAndFindByEmail() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setPhone("1234567890");
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
        assertTrue(user.getId() > 0, "ID должен быть присвоен");

        User found = userRepository.findByEmail("test@example.com");
        assertNotNull(found);
        assertEquals(user.getEmail(), found.getEmail());
        assertEquals(user.getFirstName(), found.getFirstName());
    }

    @Test
    public void testUpdateUser() {
        User user = new User();
        user.setEmail("update@example.com");
        user.setPassword("oldpass");
        user.setFirstName("Old");
        user.setLastName("Name");
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
        int userId = user.getId();

        user.setFirstName("New");
        user.setLastName("Updated");
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.update(user);

        User updated = userRepository.findByEmail("update@example.com");
        assertEquals("New", updated.getFirstName());
        assertEquals("Updated", updated.getLastName());
    }

    @Test
    public void testDeleteUser() {
        User user = new User();
        user.setEmail("delete@example.com");
        user.setPassword("pass");
        user.setFirstName("To");
        user.setLastName("Delete");
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
        int userId = user.getId();

        userRepository.delete(userId);

        User deleted = userRepository.findByEmail("delete@example.com");
        assertNull(deleted);
    }

    @Test
    public void testFindNonExistentUser() {
        User found = userRepository.findByEmail("nonexistent@example.com");
        assertNull(found);
    }
}