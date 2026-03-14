package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Booth;
import com.binhai.zhanhui.service.BoothService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 展位控制器
 * 功能 7-8：展位资源、展位实时状态查询
 */
@RestController
@RequestMapping("/api/booths")
public class BoothController {

    @Autowired
    private BoothService boothService;

    @GetMapping
    public Result<List<Booth>> getAllBooths(
            @RequestParam(required = false) Long exhibitionId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String region) {
        List<Booth> booths = boothService.searchBooths(exhibitionId, status, region);
        return Result.success(booths);
    }

    @GetMapping("/{id}")
    public Result<Booth> getBoothById(@PathVariable Long id) {
        Booth booth = boothService.getBoothById(id);
        return booth != null ? Result.success(booth) : Result.error("展位不存在");
    }

    @PostMapping
    @RequireRole({"ADMIN"})
    public Result<Booth> createBooth(@RequestBody Booth booth) {
        try {
            Booth created = boothService.createBooth(booth);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Booth> updateBooth(@PathVariable Long id, @RequestBody Booth booth) {
        try {
            Booth updated = boothService.updateBooth(id, booth);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Void> deleteBooth(@PathVariable Long id) {
        try {
            boothService.deleteBooth(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    @RequireRole({"ADMIN"})
    public Result<Void> updateBoothStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            boothService.updateBoothStatus(id, status);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
