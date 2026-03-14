package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Appointment;
import com.binhai.zhanhui.entity.Notification;
import com.binhai.zhanhui.mapper.AppointmentMapper;
import com.binhai.zhanhui.mapper.NotificationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 预约服务
 */
@Service
public class AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private NotificationMapper notificationMapper;

    public Appointment getAppointmentById(Long id) {
        return appointmentMapper.selectById(id);
    }

    public List<Appointment> getAppointmentsByCustomerId(Long customerId) {
        return appointmentMapper.selectByCustomerId(customerId);
    }

    public List<Appointment> getAppointmentsByExhibitorId(Long exhibitorId) {
        return appointmentMapper.selectByExhibitorId(exhibitorId);
    }

    public List<Appointment> searchAppointments(Long customerId, Long exhibitorId, String status) {
        return appointmentMapper.selectByCondition(customerId, exhibitorId, status);
    }

    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        appointmentMapper.insert(appointment);

        // 发送通知给参展商
        Notification notification = new Notification();
        notification.setUserId(appointment.getExhibitorId());
        notification.setTitle("新的预约申请");
        notification.setContent("有客户预约了您的时间，请及时处理");
        notification.setType("APPOINTMENT");
        notificationMapper.insert(notification);

        return appointment;
    }

    @Transactional
    public Appointment confirmAppointment(Long id, String feedback) {
        Appointment appointment = appointmentMapper.selectById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }

        appointmentMapper.updateStatus(id, "CONFIRMED", feedback);

        // 发送通知给客户
        Notification notification = new Notification();
        notification.setUserId(appointment.getCustomerId());
        notification.setTitle("预约已确认");
        notification.setContent("您的预约申请已确认，" + (feedback != null ? "备注：" + feedback : ""));
        notification.setType("APPOINTMENT");
        notificationMapper.insert(notification);

        return appointment;
    }

    @Transactional
    public Appointment rejectAppointment(Long id, String feedback) {
        Appointment appointment = appointmentMapper.selectById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }

        appointmentMapper.updateStatus(id, "REJECTED", feedback);

        // 发送通知给客户
        Notification notification = new Notification();
        notification.setUserId(appointment.getCustomerId());
        notification.setTitle("预约被拒绝");
        notification.setContent("您的预约申请未通过，" + (feedback != null ? "原因：" + feedback : ""));
        notification.setType("APPOINTMENT");
        notificationMapper.insert(notification);

        return appointment;
    }

    @Transactional
    public void deleteAppointment(Long id) {
        appointmentMapper.delete(id);
    }
}
