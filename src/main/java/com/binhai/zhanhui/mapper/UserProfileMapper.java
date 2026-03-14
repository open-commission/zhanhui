package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.UserProfile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户个人信息 Mapper
 */
@Mapper
public interface UserProfileMapper {

    UserProfile selectById(@Param("id") Long id);

    UserProfile selectByUserId(@Param("userId") Long userId);

    int insert(UserProfile profile);

    int update(UserProfile profile);
}
