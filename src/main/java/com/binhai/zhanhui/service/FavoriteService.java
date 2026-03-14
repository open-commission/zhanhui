package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Favorite;
import com.binhai.zhanhui.mapper.FavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 收藏服务
 */
@Service
public class FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    public List<Favorite> getFavoritesByCustomerId(Long customerId) {
        return favoriteMapper.selectByCustomerId(customerId);
    }

    @Transactional
    public Favorite addFavorite(Favorite favorite) {
        favoriteMapper.insert(favorite);
        return favorite;
    }

    @Transactional
    public void removeFavorite(Long id) {
        favoriteMapper.delete(id);
    }

    @Transactional
    public void removeFavoriteByCondition(Long customerId, Long exhibitorId, Long productId) {
        favoriteMapper.deleteByCondition(customerId, exhibitorId, productId);
    }
}
