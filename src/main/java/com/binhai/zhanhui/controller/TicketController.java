package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Ticket;
import com.binhai.zhanhui.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 门票控制器
 * 功能 22：票务通知、电子门票领用
 */
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public Result<List<Ticket>> getAllTickets(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long exhibitionId) {
        if (customerId != null) {
            return Result.success(ticketService.getTicketsByCustomerId(customerId));
        } else if (exhibitionId != null) {
            return Result.success(ticketService.getTicketsByExhibitionId(exhibitionId));
        }
        return Result.success(ticketService.getAllTickets());
    }

    @GetMapping("/{id}")
    public Result<Ticket> getTicketById(@PathVariable Long id) {
        Ticket ticket = ticketService.getTicketById(id);
        return ticket != null ? Result.success(ticket) : Result.error("门票不存在");
    }

    @GetMapping("/number/{ticketNumber}")
    public Result<Ticket> getTicketByTicketNumber(@PathVariable String ticketNumber) {
        Ticket ticket = ticketService.getTicketByTicketNumber(ticketNumber);
        return ticket != null ? Result.success(ticket) : Result.error("门票不存在");
    }

    @PostMapping
    @RequireRole({"CUSTOMER"})
    public Result<Ticket> createTicket(@RequestBody Ticket ticket) {
        try {
            Ticket created = ticketService.createTicket(ticket);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/use")
    @RequireRole({"ADMIN"})
    public Result<Ticket> useTicket(@PathVariable Long id) {
        try {
            Ticket used = ticketService.useTicket(id);
            return Result.success(used);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Void> deleteTicket(@PathVariable Long id) {
        try {
            ticketService.deleteTicket(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
