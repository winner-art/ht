package cn.tarena.ht.service;

import cn.tarena.ht.mapper.RoleMapper;
import cn.tarena.ht.pojo.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class RoleService {

    private final RoleMapper roleMapper;

    public RoleService(RoleMapper roleMapper) {
        this.roleMapper = roleMapper;
    }

    public List<Role> findAll() {
        return roleMapper.findAll();
    }

    public Role findById(String roleId) {
        return roleMapper.findById(roleId);
    }

    public void save(Role role) {
        if (role.getState() == null) {
            role.setState(1);
        }
        role.setCreateTime(new Date());
        roleMapper.insert(role);
    }

    public void update(Role role) {
        role.setUpdateTime(new Date());
        roleMapper.update(role);
    }

    @Transactional
    public void deleteByIds(String[] roleIds) {
        if (roleIds == null) {
            return;
        }
        for (String roleId : roleIds) {
            roleMapper.deleteById(roleId);
        }
    }

    public void updateState(String roleId, Integer state) {
        roleMapper.updateState(roleId, state);
    }
}
