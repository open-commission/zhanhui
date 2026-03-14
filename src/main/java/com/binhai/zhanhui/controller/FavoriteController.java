package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Favorite;
import com.binhai.zhanhui.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收藏控制器
 */
@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @GetMapping
    public Result<List<Favorite>> getFavorites(@RequestParam Long customerId) {
        List<Favorite> favorites = favoriteService.getFavoritesByCustomerId(customerId);
        return Result.success(favorites);
    }

    @PostMapping
    public Result<Favorite> addFavorite(@RequestBody Favorite favorite) {
        try {
            Favorite created = favoriteService.addFavorite(favorite);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> removeFavorite(@PathVariable Long id) {
        try {
            favoriteService.removeFavorite(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping
    public Result<Void> removeFavoriteByCondition(
            @RequestParam Long customerId,
            @RequestParam(required = false) Long exhibitorId,
            @RequestParam(required = false) Long productId) {
        try {
            favoriteService.removeFavoriteByCondition(customerId, exhibitorId, productId);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
