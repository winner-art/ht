package cn.tarena.ht.pojo;

/**
 * 部门，对应 SYS_DEPT 表。
 */
public class Dept extends BaseEntity {

    private String deptId;
    private String deptName;
    private String parentId;
    /** 上级部门名称，仅用于展示 */
    private String parentName;
    private Integer state;

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }
}
