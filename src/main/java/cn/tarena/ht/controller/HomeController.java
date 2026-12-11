package cn.tarena.ht.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Date;

@Controller
public class HomeController {

    // 首页入口
    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    // 转向欢迎页面
    @GetMapping("/home")
    public String home() {
        return "home/fmain";
    }

    // 转向 title 标题栏页面
    @GetMapping("/title")
    public String title(Model model) {
        model.addAttribute("now", new Date());
        return "home/title";
    }

    // 转向 home 的左侧页面
    @GetMapping("/homeLeft")
    public String homeLeft() {
        return "home/left";
    }

    // 转向 home 的操作页面
    @GetMapping("/homeMain")
    public String homeMain() {
        return "home/main";
    }

    @GetMapping("/cargoLeft")
    public String cargoLeft() {
        return "cargo/left";
    }

    @GetMapping("/cargoMain")
    public String cargoMain() {
        return "cargo/main";
    }

    @GetMapping("/baseinfoLeft")
    public String baseinfoLeft() {
        return "baseinfo/left";
    }

    @GetMapping("/baseinfoMain")
    public String baseinfoMain() {
        return "baseinfo/main";
    }

    @GetMapping("/statLeft")
    public String statLeft() {
        return "stat/left";
    }

    @GetMapping("/statMain")
    public String statMain() {
        return "stat/main";
    }

    @GetMapping("/sysadminLeft")
    public String sysadminLeft() {
        return "sysadmin/left";
    }

    @GetMapping("/sysadminMain")
    public String sysadminMain() {
        return "sysadmin/main";
    }
}
