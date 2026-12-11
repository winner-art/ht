package cn.tarena.ht.pojo;

/**
 * 角色，对应 SYS_ROLE 表。
 */
public class Role extends BaseEntity {

    private String roleId;
    private String roleName;
    private String remark;
    private Integer state;

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }
}
