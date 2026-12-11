package cn.tarena.ht.controller;

import cn.tarena.ht.pojo.Role;
import cn.tarena.ht.service.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/sysadmin/role")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("roleList", roleService.findAll());
        return "sysadmin/role/list";
    }

    @RequestMapping(value = "/tocreate", method = {RequestMethod.GET, RequestMethod.POST})
    public String tocreate(Model model) {
        Role role = new Role();
        role.setState(1);
        model.addAttribute("role", role);
        model.addAttribute("isEdit", false);
        return "sysadmin/role/form";
    }

    @RequestMapping(value = "/toupdate", method = {RequestMethod.GET, RequestMethod.POST})
    public String toupdate(@RequestParam(value = "roleId", required = false) String[] roleId, Model model) {
        String id = firstId(roleId);
        if (id == null) {
            return "redirect:/sysadmin/role/list";
        }
        Role role = roleService.findById(id);
        if (role == null) {
            return "redirect:/sysadmin/role/list";
        }
        model.addAttribute("role", role);
        model.addAttribute("isEdit", true);
        return "sysadmin/role/form";
    }

    @PostMapping("/save")
    public String save(Role role) {
        roleService.save(role);
        return "redirect:/sysadmin/role/list";
    }

    @PostMapping("/update")
    public String update(Role role) {
        roleService.update(role);
        return "redirect:/sysadmin/role/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam(value = "roleId", required = false) String[] roleId) {
        roleService.deleteByIds(roleId);
        return "redirect:/sysadmin/role/list";
    }

    @GetMapping("/start")
    public String start(@RequestParam("roleId") String roleId) {
        roleService.updateState(roleId, 1);
        return "redirect:/sysadmin/role/list";
    }

    @GetMapping("/stop")
    public String stop(@RequestParam("roleId") String roleId) {
        roleService.updateState(roleId, 0);
        return "redirect:/sysadmin/role/list";
    }

    private String firstId(String[] ids) {
        if (ids == null || ids.length == 0) {
            return null;
        }
        String id = ids[0];
        return id == null || id.trim().isEmpty() ? null : id;
    }
}
