package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Appointment;
import com.binhai.zhanhui.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 预约控制器
 * 功能 17-18：商务互动、预约洽谈发起、预约工单处理
 */
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public Result<List<Appointment>> getAllAppointments(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long exhibitorId,
            @RequestParam(required = false) String status) {
        List<Appointment> appointments = appointmentService.searchAppointments(customerId, exhibitorId, status);
        return Result.success(appointments);
    }

    @GetMapping("/{id}")
    public Result<Appointment> getAppointmentById(@PathVariable Long id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        return appointment != null ? Result.success(appointment) : Result.error("预约不存在");
    }

    @PostMapping
    @RequireRole({"CUSTOMER"})
    public Result<Appointment> createAppointment(@RequestBody Appointment appointment) {
        try {
            Appointment created = appointmentService.createAppointment(appointment);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/confirm")
    @RequireRole({"EXHIBITOR"})
    public Result<Appointment> confirmAppointment(@PathVariable Long id,
                                                   @RequestParam(required = false) String feedback) {
        try {
            Appointment confirmed = appointmentService.confirmAppointment(id, feedback);
            return Result.success(confirmed);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/reject")
    @RequireRole({"EXHIBITOR"})
    public Result<Appointment> rejectAppointment(@PathVariable Long id,
                                                  @RequestParam(required = false) String feedback) {
        try {
            Appointment rejected = appointmentService.rejectAppointment(id, feedback);
            return Result.success(rejected);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN", "EXHIBITOR", "CUSTOMER"})
    public Result<Void> deleteAppointment(@PathVariable Long id) {
        try {
            appointmentService.deleteAppointment(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
