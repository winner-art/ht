package cn.tarena.ht.mapper;

import cn.tarena.ht.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {

    User findByUserName(@Param("userName") String userName);

    List<User> findAll();

    User findById(@Param("userId") String userId);

    void insert(User user);

    void update(User user);

    void updateWithoutPassword(User user);

    void deleteById(@Param("userId") String userId);

    void updateState(@Param("userId") String userId, @Param("state") Integer state);
}
