package cn.tarena.ht.mapper;

import cn.tarena.ht.pojo.SysModule;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SysModuleMapper {

    List<SysModule> findAll();

    SysModule findById(@Param("moduleId") String moduleId);

    void insert(SysModule module);

    void update(SysModule module);

    void deleteById(@Param("moduleId") String moduleId);

    void updateState(@Param("moduleId") String moduleId, @Param("state") Integer state);
}
