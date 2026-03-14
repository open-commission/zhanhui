package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户 Mapper
 */
@Mapper
public interface UserMapper {

    User selectById(@Param("id") Long id);

    User selectByUsername(@Param("username") String username);

    List<User> selectAll();

    List<User> selectByCondition(@Param("username") String username, 
                                  @Param("role") String role, 
                                  @Param("status") String status);

    int insert(User user);

    int update(User user);

    int delete(@Param("id") Long id);

    int updateStatus(@Param("id") Long id, @Param("status") String status);
}
