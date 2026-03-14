package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Exhibition;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 展会 Mapper
 */
@Mapper
public interface ExhibitionMapper {

    Exhibition selectById(@Param("id") Long id);

    List<Exhibition> selectAll();

    List<Exhibition> selectByCondition(@Param("name") String name,
                                        @Param("theme") String theme,
                                        @Param("status") String status);

    int insert(Exhibition exhibition);

    int update(Exhibition exhibition);

    int delete(@Param("id") Long id);
}
