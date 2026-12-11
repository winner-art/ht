package cn.tarena.ht.mapper;

import cn.tarena.ht.pojo.Role;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RoleMapper {

    List<Role> findAll();

    Role findById(@Param("roleId") String roleId);

    void insert(Role role);

    void update(Role role);

    void deleteById(@Param("roleId") String roleId);

    void updateState(@Param("roleId") String roleId, @Param("state") Integer state);
}
