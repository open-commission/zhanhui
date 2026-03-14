package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 通知 Mapper
 */
@Mapper
public interface NotificationMapper {

    Notification selectById(@Param("id") Long id);

    List<Notification> selectByUserId(@Param("userId") Long userId);

    List<Notification> selectUnreadByUserId(@Param("userId") Long userId);

    List<Notification> selectAll();

    int insert(Notification notification);

    int update(Notification notification);

    int delete(@Param("id") Long id);

    int markAsRead(@Param("id") Long id);

    int markAllAsRead(@Param("userId") Long userId);
}
