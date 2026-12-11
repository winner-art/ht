package cn.tarena.ht.service;

import cn.tarena.ht.mapper.UserMapper;
import cn.tarena.ht.pojo.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 校验用户名和密码，成功返回用户，失败返回 null。
     */
    public User login(String userName, String password) {
        User user = userMapper.findByUserName(userName);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            return null;
        }
        return user;
    }

    public List<User> findAll() {
        return userMapper.findAll();
    }

    public User findById(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        userId = userId.trim();
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new IllegalArgumentException("用户ID不存在");
        }
        return user;
    }

    public void save(User user) {
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("新增用户时密码不能为空");
        }
        normalize(user);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getState() == null) {
            user.setState(1);
        }
        user.setCreateTime(new Date());
        userMapper.insert(user);
    }

    public void update(User user) {
        normalize(user);
        user.setUpdateTime(new Date());
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            userMapper.updateWithoutPassword(user);
        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userMapper.update(user);
        }
    }

    @Transactional
    public void deleteByIds(String[] userIds) {
        if (userIds == null) {
            return;
        }
        for (String userId : userIds) {
            userMapper.deleteById(userId);
        }
    }

    public void updateState(String userId, Integer state) {
        userMapper.updateState(userId, state);
    }

    private void normalize(User user) {
        if (user.getDeptId() != null && user.getDeptId().trim().isEmpty()) {
            user.setDeptId(null);
        }
    }
}
