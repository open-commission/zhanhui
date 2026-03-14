package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Announcement;
import com.binhai.zhanhui.mapper.AnnouncementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 公告服务
 */
@Service
public class AnnouncementService {

    @Autowired
    private AnnouncementMapper announcementMapper;

    public Announcement getAnnouncementById(Long id) {
        return announcementMapper.selectById(id);
    }

    public List<Announcement> getAllAnnouncements() {
        return announcementMapper.selectAll();
    }

    @Transactional
    public Announcement createAnnouncement(Announcement announcement) {
        announcementMapper.insert(announcement);
        return announcement;
    }

    @Transactional
    public Announcement updateAnnouncement(Long id, Announcement announcement) {
        Announcement existing = announcementMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("公告不存在");
        }
        announcement.setId(id);
        announcementMapper.update(announcement);
        return announcement;
    }

    @Transactional
    public void deleteAnnouncement(Long id) {
        announcementMapper.delete(id);
    }
}
