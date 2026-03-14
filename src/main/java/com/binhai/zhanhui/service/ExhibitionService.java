package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Exhibition;
import com.binhai.zhanhui.mapper.ExhibitionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 展会服务
 */
@Service
public class ExhibitionService {

    @Autowired
    private ExhibitionMapper exhibitionMapper;

    public Exhibition getExhibitionById(Long id) {
        return exhibitionMapper.selectById(id);
    }

    public List<Exhibition> getAllExhibitions() {
        return exhibitionMapper.selectAll();
    }

    public List<Exhibition> searchExhibitions(String name, String theme, String status) {
        return exhibitionMapper.selectByCondition(name, theme, status);
    }

    @Transactional
    public Exhibition createExhibition(Exhibition exhibition) {
        exhibitionMapper.insert(exhibition);
        return exhibition;
    }

    @Transactional
    public Exhibition updateExhibition(Long id, Exhibition exhibition) {
        Exhibition existing = exhibitionMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("展会不存在");
        }
        exhibition.setId(id);
        exhibitionMapper.update(exhibition);
        return exhibition;
    }

    @Transactional
    public void deleteExhibition(Long id) {
        exhibitionMapper.delete(id);
    }
}
