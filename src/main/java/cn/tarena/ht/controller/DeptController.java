package cn.tarena.ht.controller;

import cn.tarena.ht.pojo.Dept;
import cn.tarena.ht.service.DeptService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/sysadmin/dept")
public class DeptController {

    private final DeptService deptService;

    public DeptController(DeptService deptService) {
        this.deptService = deptService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("deptList", deptService.findAll());
        return "sysadmin/dept/jDeptList";
    }

    @RequestMapping(value = "/tocreate", method = {RequestMethod.GET, RequestMethod.POST})
    public String tocreate(Model model) {
        Dept dept = new Dept();
        dept.setState(1);
        model.addAttribute("dept", dept);
        model.addAttribute("deptList", deptService.findAll());
        model.addAttribute("isEdit", false);
        return "sysadmin/dept/form";
    }

    @RequestMapping(value = "/toupdate", method = {RequestMethod.GET, RequestMethod.POST})
    public String toupdate(@RequestParam(value = "deptId", required = false) String[] deptId, Model model) {
        String id = firstId(deptId);
        if (id == null) {
            return "redirect:/sysadmin/dept/list";
        }
        Dept dept = deptService.findById(id);
        if (dept == null) {
            return "redirect:/sysadmin/dept/list";
        }
        model.addAttribute("dept", dept);
        model.addAttribute("deptList", deptService.findAll());
        model.addAttribute("isEdit", true);
        return "sysadmin/dept/form";
    }

    @PostMapping("/save")
    public String save(Dept dept) {
        deptService.save(dept);
        return "redirect:/sysadmin/dept/list";
    }

    @PostMapping("/update")
    public String update(Dept dept) {
        deptService.update(dept);
        return "redirect:/sysadmin/dept/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam(value = "deptId", required = false) String[] deptId) {
        deptService.deleteByIds(deptId);
        return "redirect:/sysadmin/dept/list";
    }

    @GetMapping("/start")
    public String start(@RequestParam("deptId") String deptId) {
        deptService.updateState(deptId, 1);
        return "redirect:/sysadmin/dept/list";
    }

    @GetMapping("/stop")
    public String stop(@RequestParam("deptId") String deptId) {
        deptService.updateState(deptId, 0);
        return "redirect:/sysadmin/dept/list";
    }

    private String firstId(String[] ids) {
        if (ids == null || ids.length == 0) {
            return null;
        }
        String id = ids[0];
        return id == null || id.trim().isEmpty() ? null : id;
    }
}
