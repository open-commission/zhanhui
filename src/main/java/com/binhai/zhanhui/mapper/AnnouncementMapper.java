package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Announcement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 公告 Mapper
 */
@Mapper
public interface AnnouncementMapper {

    Announcement selectById(@Param("id") Long id);

    List<Announcement> selectAll();

    int insert(Announcement announcement);

    int update(Announcement announcement);

    int delete(@Param("id") Long id);
}
