package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Favorite;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 收藏 Mapper
 */
@Mapper
public interface FavoriteMapper {

    Favorite selectById(@Param("id") Long id);

    List<Favorite> selectByCustomerId(@Param("customerId") Long customerId);

    int insert(Favorite favorite);

    int delete(@Param("id") Long id);

    int deleteByCondition(@Param("customerId") Long customerId,
                          @Param("exhibitorId") Long exhibitorId,
                          @Param("productId") Long productId);
}
