package cn.tarena.ht.service;

import cn.tarena.ht.mapper.SysModuleMapper;
import cn.tarena.ht.pojo.SysModule;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class SysModuleService {

    private final SysModuleMapper sysModuleMapper;

    public SysModuleService(SysModuleMapper sysModuleMapper) {
        this.sysModuleMapper = sysModuleMapper;
    }

    public List<SysModule> findAll() {
        return sysModuleMapper.findAll();
    }

    public SysModule findById(String moduleId) {
        return sysModuleMapper.findById(moduleId);
    }

    public void save(SysModule module) {
        normalize(module);
        if (module.getState() == null) {
            module.setState(1);
        }
        module.setCreateTime(new Date());
        sysModuleMapper.insert(module);
    }

    public void update(SysModule module) {
        normalize(module);
        module.setUpdateTime(new Date());
        sysModuleMapper.update(module);
    }

    @Transactional
    public void deleteByIds(String[] moduleIds) {
        if (moduleIds == null) {
            return;
        }
        for (String moduleId : moduleIds) {
            sysModuleMapper.deleteById(moduleId);
        }
    }

    public void updateState(String moduleId, Integer state) {
        sysModuleMapper.updateState(moduleId, state);
    }

    private void normalize(SysModule module) {
        if (module.getParentId() != null && module.getParentId().trim().isEmpty()) {
            module.setParentId(null);
        }
    }
}
