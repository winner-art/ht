package cn.tarena.ht.service;

import cn.tarena.ht.mapper.UserMapper;
import cn.tarena.ht.pojo.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    private UserService userService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @BeforeEach
    void setUp() {
        userService = new UserService(userMapper);
    }

    @Test
    void loginReturnsUserWhenPasswordMatches() {
        User user = user("U001", "admin", encoder.encode("123456"), 1);
        when(userMapper.findByUserName("admin")).thenReturn(user);

        assertSame(user, userService.login("admin", "123456"));
    }

    @Test
    void loginReturnsNullWhenPasswordIsWrong() {
        when(userMapper.findByUserName("admin"))
                .thenReturn(user("U001", "admin", encoder.encode("123456"), 1));

        assertNull(userService.login("admin", "bad"));
    }

    @Test
    void loginReturnsNullWhenUserNotFound() {
        when(userMapper.findByUserName("nobody")).thenReturn(null);

        assertNull(userService.login("nobody", "123456"));
    }

    @Test
    void saveEncodesPasswordAndFillsDefaults() {
        User user = user(null, "tony", "123456", null);

        userService.save(user);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userMapper).insert(captor.capture());
        User saved = captor.getValue();
        assertNotEquals("123456", saved.getPassword());
        assertTrue(encoder.matches("123456", saved.getPassword()));
        assertEquals(Integer.valueOf(1), saved.getState());
        assertNotNull(saved.getCreateTime());
    }

    @Test
    void saveRejectsBlankPassword() {
        User user = user(null, "tony", "  ", 1);

        assertThrows(IllegalArgumentException.class, () -> userService.save(user));
        verifyNoInteractions(userMapper);
    }

    @Test
    void updateKeepsOldPasswordWhenBlank() {
        User user = user("U001", "admin", "", 1);

        userService.update(user);

        verify(userMapper).updateWithoutPassword(user);
        verify(userMapper, never()).update(any(User.class));
        assertNotNull(user.getUpdateTime());
    }

    @Test
    void updateEncodesNewPassword() {
        User user = user("U001", "admin", "newpass", 1);

        userService.update(user);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userMapper).update(captor.capture());
        assertNotEquals("newpass", captor.getValue().getPassword());
        assertTrue(encoder.matches("newpass", captor.getValue().getPassword()));
    }

    @Test
    void deleteByIdsIgnoresNull() {
        userService.deleteByIds(null);

        verifyNoInteractions(userMapper);
    }

    @Test
    void deleteByIdsDeletesEveryId() {
        userService.deleteByIds(new String[]{"U001", "U002"});

        verify(userMapper).deleteById("U001");
        verify(userMapper).deleteById("U002");
    }

    @Test
    void updateStateDelegatesToMapper() {
        userService.updateState("U001", 0);

        verify(userMapper).updateState("U001", 0);
    }

    private User user(String id, String name, String password, Integer state) {
        User user = new User();
        user.setUserId(id);
        user.setUserName(name);
        user.setPassword(password);
        user.setState(state);
        return user;
    }
}
