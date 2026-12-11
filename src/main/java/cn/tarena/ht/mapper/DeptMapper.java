package cn.tarena.ht.mapper;

import cn.tarena.ht.pojo.Dept;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DeptMapper {

    List<Dept> findAll();

    Dept findById(@Param("deptId") String deptId);

    void insert(Dept dept);

    void update(Dept dept);

    void deleteById(@Param("deptId") String deptId);

    void updateState(@Param("deptId") String deptId, @Param("state") Integer state);
}
