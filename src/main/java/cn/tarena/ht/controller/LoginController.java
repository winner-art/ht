package cn.tarena.ht.controller;

import cn.tarena.ht.pojo.CurrentUser;
import cn.tarena.ht.pojo.User;
import cn.tarena.ht.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

/**
 * 登录入口：GET 返回登录页，POST 返回 JSON 结果，由前端跳转首页。
 */
@Controller
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "sysadmin/login/login";
    }

    @PostMapping("/login")
    @ResponseBody
    public Map<String, Object> login(@RequestParam String userName,
                                     @RequestParam String password,
                                     HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User user = userService.login(userName, password);
        if (user == null) {
            result.put("success", false);
            result.put("message", "用户名或密码错误");
            return result;
        }
        if (user.getState() == null || user.getState() != 1) {
            result.put("success", false);
            result.put("message", "账号已被禁用");
            return result;
        }
        session.setAttribute("currentUser", new CurrentUser(user.getUserName(), "汇通物流"));
        result.put("success", true);
        result.put("redirect", "/home");
        return result;
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
