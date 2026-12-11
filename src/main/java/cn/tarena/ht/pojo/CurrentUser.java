package cn.tarena.ht.pojo;

import java.io.Serializable;

/**
 * 登录会话中的当前用户，后续接入真实用户体系后可替换。
 */
public class CurrentUser implements Serializable {

    private String name;
    private String deptName;

    public CurrentUser() {
    }

    public CurrentUser(String name, String deptName) {
        this.name = name;
        this.deptName = deptName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
}
