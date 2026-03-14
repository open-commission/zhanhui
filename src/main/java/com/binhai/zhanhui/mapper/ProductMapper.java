package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 展品 Mapper
 */
@Mapper
public interface ProductMapper {

    Product selectById(@Param("id") Long id);

    List<Product> selectByExhibitorId(@Param("exhibitorId") Long exhibitorId);

    List<Product> selectByExhibitionId(@Param("exhibitionId") Long exhibitionId);

    List<Product> selectByCondition(@Param("exhibitorId") Long exhibitorId,
                                     @Param("exhibitionId") Long exhibitionId,
                                     @Param("category") String category);

    int insert(Product product);

    int update(Product product);

    int delete(@Param("id") Long id);
}
