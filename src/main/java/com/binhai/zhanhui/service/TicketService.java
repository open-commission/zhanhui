package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Ticket;
import com.binhai.zhanhui.mapper.TicketMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * 门票服务
 */
@Service
public class TicketService {

    @Autowired
    private TicketMapper ticketMapper;

    public Ticket getTicketById(Long id) {
        return ticketMapper.selectById(id);
    }

    public Ticket getTicketByTicketNumber(String ticketNumber) {
        return ticketMapper.selectByTicketNumber(ticketNumber);
    }

    public List<Ticket> getTicketsByCustomerId(Long customerId) {
        return ticketMapper.selectByCustomerId(customerId);
    }

    public List<Ticket> getTicketsByExhibitionId(Long exhibitionId) {
        return ticketMapper.selectByExhibitionId(exhibitionId);
    }

    public List<Ticket> getAllTickets() {
        return ticketMapper.selectAll();
    }

    @Transactional
    public Ticket createTicket(Ticket ticket) {
        // 生成唯一票号
        String ticketNumber = "T" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) 
                + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        ticket.setTicketNumber(ticketNumber);
        ticket.setQrCode(ticketNumber); // 简化处理，票号即二维码
        ticket.setStatus("UNUSED");
        ticketMapper.insert(ticket);
        return ticket;
    }

    @Transactional
    public Ticket useTicket(Long id) {
        Ticket ticket = ticketMapper.selectById(id);
        if (ticket == null) {
            throw new RuntimeException("门票不存在");
        }
        ticketMapper.useTicket(id);
        return ticket;
    }

    @Transactional
    public void deleteTicket(Long id) {
        ticketMapper.delete(id);
    }
}
