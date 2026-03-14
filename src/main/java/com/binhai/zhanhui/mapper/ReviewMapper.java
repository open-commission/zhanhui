package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Review;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 评价 Mapper
 */
@Mapper
public interface ReviewMapper {

    Review selectById(@Param("id") Long id);

    List<Review> selectByExhibitorId(@Param("exhibitorId") Long exhibitorId);

    List<Review> selectByExhibitionId(@Param("exhibitionId") Long exhibitionId);

    List<Review> selectByCondition(@Param("customerId") Long customerId,
                                    @Param("exhibitorId") Long exhibitorId,
                                    @Param("exhibitionId") Long exhibitionId);

    int insert(Review review);

    int update(Review review);

    int delete(@Param("id") Long id);

    Double selectAverageRating(@Param("exhibitorId") Long exhibitorId);
}
