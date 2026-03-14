package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Application;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 参展申请 Mapper
 */
@Mapper
public interface ApplicationMapper {

    Application selectById(@Param("id") Long id);

    List<Application> selectAll();

    List<Application> selectByCondition(@Param("exhibitionId") Long exhibitionId,
                                         @Param("exhibitorId") Long exhibitorId,
                                         @Param("status") String status);

    int insert(Application application);

    int update(Application application);

    int delete(@Param("id") Long id);

    int updateStatus(@Param("id") Long id, 
                     @Param("status") String status, 
                     @Param("feedback") String feedback,
                     @Param("reviewedBy") Long reviewedBy);
}
