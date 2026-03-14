package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 预约 Mapper
 */
@Mapper
public interface AppointmentMapper {

    Appointment selectById(@Param("id") Long id);

    List<Appointment> selectByCustomerId(@Param("customerId") Long customerId);

    List<Appointment> selectByExhibitorId(@Param("exhibitorId") Long exhibitorId);

    List<Appointment> selectByCondition(@Param("customerId") Long customerId,
                                         @Param("exhibitorId") Long exhibitorId,
                                         @Param("status") String status);

    int insert(Appointment appointment);

    int update(Appointment appointment);

    int delete(@Param("id") Long id);

    int updateStatus(@Param("id") Long id, 
                     @Param("status") String status, 
                     @Param("feedback") String feedback);
}
