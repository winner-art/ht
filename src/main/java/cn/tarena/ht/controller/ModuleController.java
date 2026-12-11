package cn.tarena.ht.controller;

import cn.tarena.ht.pojo.SysModule;
import cn.tarena.ht.service.SysModuleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/sysadmin/module")
public class ModuleController {

    private final SysModuleService sysModuleService;

    public ModuleController(SysModuleService sysModuleService) {
        this.sysModuleService = sysModuleService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("moduleList", sysModuleService.findAll());
        return "sysadmin/module/list";
    }

    @RequestMapping(value = "/tocreate", method = {RequestMethod.GET, RequestMethod.POST})
    public String tocreate(Model model) {
        SysModule module = new SysModule();
        module.setState(1);
        model.addAttribute("module", module);
        model.addAttribute("moduleList", sysModuleService.findAll());
        model.addAttribute("isEdit", false);
        return "sysadmin/module/form";
    }

    @RequestMapping(value = "/toupdate", method = {RequestMethod.GET, RequestMethod.POST})
    public String toupdate(@RequestParam(value = "moduleId", required = false) String[] moduleId, Model model) {
        String id = firstId(moduleId);
        if (id == null) {
            return "redirect:/sysadmin/module/list";
        }
        SysModule module = sysModuleService.findById(id);
        if (module == null) {
            return "redirect:/sysadmin/module/list";
        }
        model.addAttribute("module", module);
        model.addAttribute("moduleList", sysModuleService.findAll());
        model.addAttribute("isEdit", true);
        return "sysadmin/module/form";
    }

    @PostMapping("/save")
    public String save(SysModule module) {
        sysModuleService.save(module);
        return "redirect:/sysadmin/module/list";
    }

    @PostMapping("/update")
    public String update(SysModule module) {
        sysModuleService.update(module);
        return "redirect:/sysadmin/module/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam(value = "moduleId", required = false) String[] moduleId) {
        sysModuleService.deleteByIds(moduleId);
        return "redirect:/sysadmin/module/list";
    }

    @GetMapping("/start")
    public String start(@RequestParam("moduleId") String moduleId) {
        sysModuleService.updateState(moduleId, 1);
        return "redirect:/sysadmin/module/list";
    }

    @GetMapping("/stop")
    public String stop(@RequestParam("moduleId") String moduleId) {
        sysModuleService.updateState(moduleId, 0);
        return "redirect:/sysadmin/module/list";
    }

    private String firstId(String[] ids) {
        if (ids == null || ids.length == 0) {
            return null;
        }
        String id = ids[0];
        return id == null || id.trim().isEmpty() ? null : id;
    }
}
