package com.binhai.zhanhui.mapper;

import com.binhai.zhanhui.entity.Ticket;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 门票 Mapper
 */
@Mapper
public interface TicketMapper {

    Ticket selectById(@Param("id") Long id);

    Ticket selectByTicketNumber(@Param("ticketNumber") String ticketNumber);

    List<Ticket> selectByCustomerId(@Param("customerId") Long customerId);

    List<Ticket> selectByExhibitionId(@Param("exhibitionId") Long exhibitionId);

    List<Ticket> selectAll();

    int insert(Ticket ticket);

    int update(Ticket ticket);

    int delete(@Param("id") Long id);

    int useTicket(@Param("id") Long id);
}
