package cn.tarena.ht.service;

import cn.tarena.ht.mapper.DeptMapper;
import cn.tarena.ht.pojo.Dept;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class DeptService {

    private final DeptMapper deptMapper;

    public DeptService(DeptMapper deptMapper) {
        this.deptMapper = deptMapper;
    }

    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    public Dept findById(String deptId) {
        return deptMapper.findById(deptId);
    }

    public void save(Dept dept) {
        normalize(dept);
        if (dept.getState() == null) {
            dept.setState(1);
        }
        dept.setCreateTime(new Date());
        deptMapper.insert(dept);
    }

    public void update(Dept dept) {
        normalize(dept);
        dept.setUpdateTime(new Date());
        deptMapper.update(dept);
    }

    @Transactional
    public void deleteByIds(String[] deptIds) {
        if (deptIds == null) {
            return;
        }
        for (String deptId : deptIds) {
            deptMapper.deleteById(deptId);
        }
    }

    public void updateState(String deptId, Integer state) {
        deptMapper.updateState(deptId, state);
    }

    private void normalize(Dept dept) {
        if (dept.getParentId() != null && dept.getParentId().trim().isEmpty()) {
            dept.setParentId(null);
        }
    }
}
