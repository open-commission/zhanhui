package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Exhibition;
import com.binhai.zhanhui.service.ExhibitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 展会控制器
 * 功能 5-6：展会地图、展会信息管理
 */
@RestController
@RequestMapping("/api/exhibitions")
public class ExhibitionController {

    @Autowired
    private ExhibitionService exhibitionService;

    @GetMapping
    public Result<List<Exhibition>> getAllExhibitions(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String theme,
            @RequestParam(required = false) String status) {
        List<Exhibition> exhibitions = exhibitionService.searchExhibitions(name, theme, status);
        return Result.success(exhibitions);
    }

    @GetMapping("/{id}")
    public Result<Exhibition> getExhibitionById(@PathVariable Long id) {
        Exhibition exhibition = exhibitionService.getExhibitionById(id);
        return exhibition != null ? Result.success(exhibition) : Result.error("展会不存在");
    }

    @PostMapping
    @RequireRole({"ADMIN"})
    public Result<Exhibition> createExhibition(@RequestBody Exhibition exhibition) {
        try {
            Exhibition created = exhibitionService.createExhibition(exhibition);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Exhibition> updateExhibition(@PathVariable Long id, @RequestBody Exhibition exhibition) {
        try {
            Exhibition updated = exhibitionService.updateExhibition(id, exhibition);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Void> deleteExhibition(@PathVariable Long id) {
        try {
            exhibitionService.deleteExhibition(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
