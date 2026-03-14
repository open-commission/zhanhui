package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Booth;
import com.binhai.zhanhui.mapper.BoothMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 展位服务
 */
@Service
public class BoothService {

    @Autowired
    private BoothMapper boothMapper;

    public Booth getBoothById(Long id) {
        return boothMapper.selectById(id);
    }

    public List<Booth> getBoothsByExhibitionId(Long exhibitionId) {
        return boothMapper.selectByExhibitionId(exhibitionId);
    }

    public List<Booth> searchBooths(Long exhibitionId, String status, String region) {
        return boothMapper.selectByCondition(exhibitionId, status, region);
    }

    @Transactional
    public Booth createBooth(Booth booth) {
        boothMapper.insert(booth);
        return booth;
    }

    @Transactional
    public Booth updateBooth(Long id, Booth booth) {
        Booth existing = boothMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("展位不存在");
        }
        booth.setId(id);
        boothMapper.update(booth);
        return booth;
    }

    @Transactional
    public void deleteBooth(Long id) {
        boothMapper.delete(id);
    }

    @Transactional
    public void updateBoothStatus(Long id, String status) {
        boothMapper.updateStatus(id, status);
    }
}
