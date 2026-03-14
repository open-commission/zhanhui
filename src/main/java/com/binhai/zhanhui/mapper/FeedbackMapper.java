package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Feedback;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 留言反馈 Mapper
 */
@Mapper
public interface FeedbackMapper {

    Feedback selectById(@Param("id") Long id);

    List<Feedback> selectAll();

    List<Feedback> selectByCondition(@Param("userId") Long userId,
                                      @Param("type") String type,
                                      @Param("status") String status);

    int insert(Feedback feedback);

    int update(Feedback feedback);

    int delete(@Param("id") Long id);

    int reply(@Param("id") Long id, @Param("reply") String reply);
}
