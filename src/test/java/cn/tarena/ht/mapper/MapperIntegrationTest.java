package cn.tarena.ht.mapper;

import cn.tarena.ht.pojo.Dept;
import cn.tarena.ht.pojo.Role;
import cn.tarena.ht.pojo.SysModule;
import cn.tarena.ht.pojo.User;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.jdbc.Sql;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@MybatisTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:mappertest;MODE=Oracle;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "mybatis.configuration.map-underscore-to-camel-case=true"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = {"/schema.sql", "/mapper-test-data.sql"})
class MapperIntegrationTest {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private SysModuleMapper moduleMapper;

    @Test
    void userFindByUserName() {
        User user = userMapper.findByUserName("admin");

        assertNotNull(user);
        assertEquals("U001", user.getUserId());
        assertEquals("D001", user.getDeptId());
        assertEquals("pwd1", user.getPassword());
    }

    @Test
    void userFindAllJoinsDeptName() {
        List<User> users = userMapper.findAll();

        assertEquals(2, users.size());
        assertEquals("admin", users.get(0).getUserName());
        assertEquals("总公司", users.get(0).getDeptName());
        assertEquals("北京分公司", users.get(1).getDeptName());
    }

    @Test
    void userInsertAndDelete() {
        User user = new User();
        user.setUserId("U009");
        user.setUserName("tony");
        user.setPassword("pwd9");
        user.setDeptId("D002");
        user.setState(1);
        user.setCreateTime(new Date());

        userMapper.insert(user);
        User saved = userMapper.findById("U009");
        assertNotNull(saved);
        assertEquals("tony", saved.getUserName());
        assertEquals("北京分公司", saved.getDeptName());

        userMapper.deleteById("U009");
        assertNull(userMapper.findById("U009"));
    }

    @Test
    void userUpdateWithoutPasswordKeepsPassword() {
        User user = userMapper.findByUserName("admin");
        user.setUserName("admin2");
        user.setDeptId("D002");
        user.setState(1);
        user.setUpdateTime(new Date());

        userMapper.updateWithoutPassword(user);

        User updated = userMapper.findByUserName("admin2");
        assertNotNull(updated);
        assertEquals("pwd1", updated.getPassword());
        assertEquals("D002", updated.getDeptId());
    }

    @Test
    void userUpdateWithPassword() {
        User user = userMapper.findByUserName("admin");
        user.setPassword("newpwd");
        user.setUpdateTime(new Date());

        userMapper.update(user);

        assertEquals("newpwd", userMapper.findByUserName("admin").getPassword());
    }

    @Test
    void userUpdateState() {
        userMapper.updateState("U001", 0);

        assertEquals(Integer.valueOf(0), userMapper.findById("U001").getState());
    }

    @Test
    void deptFindAllReturnsParentName() {
        List<Dept> depts = deptMapper.findAll();

        assertEquals(2, depts.size());
        assertEquals("总公司", depts.get(0).getDeptName());
        assertNull(depts.get(0).getParentName());
        assertEquals("总公司", depts.get(1).getParentName());
    }

    @Test
    void deptInsertUpdateDelete() {
        Dept dept = new Dept();
        dept.setDeptId("D009");
        dept.setDeptName("测试部");
        dept.setParentId("D001");
        dept.setState(1);
        dept.setCreateTime(new Date());

        deptMapper.insert(dept);
        assertEquals("测试部", deptMapper.findById("D009").getDeptName());

        dept.setDeptName("测试部2");
        dept.setState(0);
        dept.setUpdateTime(new Date());
        deptMapper.update(dept);
        assertEquals("测试部2", deptMapper.findById("D009").getDeptName());
        assertEquals(Integer.valueOf(0), deptMapper.findById("D009").getState());

        deptMapper.deleteById("D009");
        assertNull(deptMapper.findById("D009"));
    }

    @Test
    void deptUpdateState() {
        deptMapper.updateState("D002", 0);

        assertEquals(Integer.valueOf(0), deptMapper.findById("D002").getState());
    }

    @Test
    void roleCrud() {
        Role role = new Role();
        role.setRoleId("R009");
        role.setRoleName("测试角色");
        role.setRemark("备注");
        role.setState(1);
        role.setCreateTime(new Date());

        roleMapper.insert(role);
        assertEquals("测试角色", roleMapper.findById("R009").getRoleName());
        assertEquals(2, roleMapper.findAll().size());

        role.setRoleName("测试角色2");
        role.setState(0);
        role.setUpdateTime(new Date());
        roleMapper.update(role);
        assertEquals("测试角色2", roleMapper.findById("R009").getRoleName());

        roleMapper.updateState("R009", 1);
        assertEquals(Integer.valueOf(1), roleMapper.findById("R009").getState());

        roleMapper.deleteById("R009");
        assertNull(roleMapper.findById("R009"));
    }

    @Test
    void moduleFindAllReturnsParentName() {
        List<SysModule> modules = moduleMapper.findAll();

        assertEquals(2, modules.size());
        assertEquals("货运管理", modules.get(0).getModuleName());
        assertEquals("货运管理", modules.get(1).getParentName());
        assertEquals("/sysadmin/dept/list", modules.get(1).getModuleUrl());
    }

    @Test
    void moduleCrud() {
        SysModule module = new SysModule();
        module.setModuleId("M009");
        module.setModuleName("测试模块");
        module.setParentId("M001");
        module.setModuleUrl("/test");
        module.setState(1);
        module.setCreateTime(new Date());

        moduleMapper.insert(module);
        assertEquals("测试模块", moduleMapper.findById("M009").getModuleName());
        assertEquals("货运管理", moduleMapper.findById("M009").getParentName());

        module.setModuleName("测试模块2");
        module.setModuleUrl("/test2");
        module.setUpdateTime(new Date());
        moduleMapper.update(module);
        assertEquals("/test2", moduleMapper.findById("M009").getModuleUrl());

        moduleMapper.updateState("M009", 0);
        assertEquals(Integer.valueOf(0), moduleMapper.findById("M009").getState());

        moduleMapper.deleteById("M009");
        assertNull(moduleMapper.findById("M009"));
    }
}
