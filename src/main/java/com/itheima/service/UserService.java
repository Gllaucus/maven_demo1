package com.itheima.service;

import com.itheima.mapper.UserMapper;
import com.itheima.pojo.User;
import com.itheima.util.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

public class UserService {
    private SqlSessionFactory sqlSessionFactory = SqlSessionFactoryUtils.getSqlSessionFactory();

    //登录方法
    public User login(String username, String password) {
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        User user = mapper.login(username, password);
        sqlSession.close();
        return user;
    }

    //注册方法
    //返回值告诉我们是否注册成功了
    public boolean register(User user) {
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        User u = mapper.selectByUsername(user.getUsername());
        if (u == null) {
            //u为null，说明未找到username对应的用户，即用户名不重复，可以注册
            mapper.add(user);
            //注册操作记得提交事务
            sqlSession.commit();
            sqlSession.close();
        }
        sqlSession.close();
        return u == null;
    }
    
    // 检查用户名是否存在
    public boolean checkUsernameExists(String username) {
        // 打印调试信息
        System.out.println("UserService检查用户名: " + username);
        
        if (username == null || username.trim().isEmpty()) {
            System.out.println("用户名为空，返回false");
            return false; // 空用户名视为不存在
        }
        
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        User user = mapper.selectByUsername(username);
        sqlSession.close();
        
        // 打印查询结果
        System.out.println("查询结果user: " + user);
        boolean exists = user != null;
        System.out.println("用户名是否存在: " + exists);
        
        return exists;
    }
}