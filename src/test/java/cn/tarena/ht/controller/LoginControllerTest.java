package cn.tarena.ht.controller;

import cn.tarena.ht.pojo.CurrentUser;
import cn.tarena.ht.pojo.User;
import cn.tarena.ht.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class LoginControllerTest {

    private UserService userService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        userService = mock(UserService.class);
        mockMvc = MockMvcBuilders.standaloneSetup(new LoginController(userService)).build();
    }

    @Test
    void loginWritesSessionAndReturnsRedirectForValidUser() throws Exception {
        when(userService.login("admin", "123456")).thenReturn(user("admin", 1));
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/login")
                        .param("userName", "admin")
                        .param("password", "123456")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.redirect").value("/home"));

        CurrentUser currentUser = (CurrentUser) session.getAttribute("currentUser");
        assertNotNull(currentUser);
        assertEquals("admin", currentUser.getName());
    }

    @Test
    void loginReturnsErrorWhenCredentialsAreInvalid() throws Exception {
        when(userService.login("admin", "bad")).thenReturn(null);
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/login")
                        .param("userName", "admin")
                        .param("password", "bad")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("用户名或密码错误"));

        assertNull(session.getAttribute("currentUser"));
    }

    @Test
    void loginRejectsDisabledUser() throws Exception {
        when(userService.login("lisi", "123456")).thenReturn(user("lisi", 0));
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/login")
                        .param("userName", "lisi")
                        .param("password", "123456")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("账号已被禁用"));

        assertNull(session.getAttribute("currentUser"));
    }

    @Test
    void loginRejectsUserWithNullState() throws Exception {
        when(userService.login("ghost", "123456")).thenReturn(user("ghost", null));
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/login")
                        .param("userName", "ghost")
                        .param("password", "123456")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("账号已被禁用"));

        assertNull(session.getAttribute("currentUser"));
    }

    @Test
    void logoutInvalidatesSessionAndRedirects() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(get("/logout").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        assertTrue(session.isInvalid());
    }

    private User user(String name, Integer state) {
        User user = new User();
        user.setUserName(name);
        user.setState(state);
        return user;
    }
}
