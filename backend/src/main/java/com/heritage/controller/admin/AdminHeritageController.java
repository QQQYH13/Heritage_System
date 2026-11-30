package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import com.heritage.entity.Heritage;
import com.heritage.service.HeritageService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端文化遗产
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/heritage")
public class AdminHeritageController {

    @Resource
    private HeritageService heritageService;

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer categoryId,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) Integer status,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(heritageService.page(categoryId, keyword, status, page, size));
    }

    @PostMapping("/add")
    public Result add(@RequestBody Heritage heritage) {
        heritageService.add(heritage);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Heritage heritage) {
        heritageService.update(heritage);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        heritageService.delete(id);
        return Result.success();
    }

    @PutMapping("/{id}/status")
    public Result updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        heritageService.updateStatus(id, status);
        return Result.success();
    }
}
