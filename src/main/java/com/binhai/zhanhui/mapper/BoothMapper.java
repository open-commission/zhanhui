package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Booth;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 展位 Mapper
 */
@Mapper
public interface BoothMapper {

    Booth selectById(@Param("id") Long id);

    List<Booth> selectByExhibitionId(@Param("exhibitionId") Long exhibitionId);

    List<Booth> selectByCondition(@Param("exhibitionId") Long exhibitionId,
                                   @Param("status") String status,
                                   @Param("region") String region);

    int insert(Booth booth);

    int update(Booth booth);

    int delete(@Param("id") Long id);

    int updateStatus(@Param("id") Long id, @Param("status") String status);
}
