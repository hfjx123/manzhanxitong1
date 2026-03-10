package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.BoothApplication;
import com.authguard.usersystem.service.BoothApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booth-applications")
public class BoothApplicationController {

    @Autowired
    private BoothApplicationService boothApplicationService;

    // 根据参展商 ID 查询展位申请
    @GetMapping("/exhibitor/{exhibitorId}")
    public List<BoothApplication> getBoothApplicationsByExhibitorId(@PathVariable Long exhibitorId) {
        return boothApplicationService.findByExhibitorId(exhibitorId);
    }

    // 新建展位申请（状态固定为 0，时间由数据库生成）
    @PostMapping
    public String createBoothApplication(@RequestBody BoothApplication boothApplication) {
        boothApplication.setCreateBy("system");
        int result = boothApplicationService.createBoothApplication(boothApplication);
        return result > 0 ? "新建展位申请成功" : "新建展位申请失败";
    }

    // 根据参展商 ID 和展位 ID 修改展位申请
    @PutMapping("/exhibitor/{exhibitorId}")
    public String updateBoothApplication(@PathVariable Long exhibitorId, @RequestBody BoothApplication boothApplication) {
        boothApplication.setExhibitorId(exhibitorId);
        boothApplication.setUpdateBy("system");

        // 查找特定展位申请
        List<BoothApplication> existingApplications = boothApplicationService.findByExhibitorId(exhibitorId);
        BoothApplication existingApplication = existingApplications.stream()
                .filter(app -> app.getBoothId().equals(boothApplication.getBoothId()))
                .findFirst()
                .orElse(null);

        if (existingApplication == null) {
            return "展位申请不存在";
        }

        StringBuilder changes = new StringBuilder();
        if (!existingApplication.getBoothId().equals(boothApplication.getBoothId())) {
            changes.append("展位ID从 '").append(existingApplication.getBoothId()).append("' 修改为 '").append(boothApplication.getBoothId()).append("'; ");
        }
        if (boothApplication.getRemark() != null && !boothApplication.getRemark().equals(existingApplication.getRemark())) {
            changes.append("备注从 '").append(existingApplication.getRemark()).append("' 修改为 '").append(boothApplication.getRemark()).append("'; ");
        }
        if (!existingApplication.getStatus().equals(boothApplication.getStatus())) {
            changes.append("状态从 '").append(existingApplication.getStatus()).append("' 修改为 '").append(boothApplication.getStatus()).append("'; ");
        }

        int result = boothApplicationService.updateBoothApplication(boothApplication);
        if (result > 0) {
            return changes.length() > 0 ? "修改成功，变更内容：" + changes.toString() : "修改成功，无字段变更";
        } else {
            return "修改展位申请失败";
        }
    }
}