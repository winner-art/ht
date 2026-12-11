package cn.tarena.ht.controller;

import cn.tarena.ht.pojo.User;
import cn.tarena.ht.service.DeptService;
import cn.tarena.ht.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/sysadmin/user")
public class UserController {

    private final UserService userService;
    private final DeptService deptService;

    public UserController(UserService userService, DeptService deptService) {
        this.userService = userService;
        this.deptService = deptService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("userList", userService.findAll());
        return "sysadmin/user/list";
    }

    @RequestMapping(value = "/tocreate", method = {RequestMethod.GET, RequestMethod.POST})
    public String tocreate(Model model) {
        User user = new User();
        user.setState(1);
        model.addAttribute("user", user);
        model.addAttribute("deptList", deptService.findAll());
        model.addAttribute("isEdit", false);
        return "sysadmin/user/form";
    }

    @RequestMapping(value = "/toupdate", method = {RequestMethod.GET, RequestMethod.POST})
    public String toupdate(@RequestParam(value = "userId", required = false) String[] userId, Model model) {
        String id = firstId(userId);
        if (id == null) {
            return "redirect:/sysadmin/user/list";
        }
        User user = userService.findById(id);
        if (user == null) {
            return "redirect:/sysadmin/user/list";
        }
        model.addAttribute("user", user);
        model.addAttribute("deptList", deptService.findAll());
        model.addAttribute("isEdit", true);
        return "sysadmin/user/form";
    }

    @PostMapping("/save")
    public String save(User user) {
        userService.save(user);
        return "redirect:/sysadmin/user/list";
    }

    @PostMapping("/update")
    public String update(User user) {
        userService.update(user);
        return "redirect:/sysadmin/user/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam(value = "userId", required = false) String[] userId) {
        userService.deleteByIds(userId);
        return "redirect:/sysadmin/user/list";
    }

    @GetMapping("/start")
    public String start(@RequestParam("userId") String userId) {
        userService.updateState(userId, 1);
        return "redirect:/sysadmin/user/list";
    }

    @GetMapping("/stop")
    public String stop(@RequestParam("userId") String userId) {
        userService.updateState(userId, 0);
        return "redirect:/sysadmin/user/list";
    }

    private String firstId(String[] ids) {
        if (ids == null || ids.length == 0) {
            return null;
        }
        String id = ids[0];
        return id == null || id.trim().isEmpty() ? null : id;
    }
}
