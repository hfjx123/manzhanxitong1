package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Exhibitor;
import com.authguard.usersystem.service.ExhibitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exhibitors")
public class ExhibitorController {

    @Autowired
    private ExhibitorService exhibitorService;

    // 根据参展商 u_id 查询
    @GetMapping("/user/{uId}")
    public List<Exhibitor> getExhibitorsByUId(@PathVariable String uId) {
        return exhibitorService.findByUId(uId);
    }

    // 新建参展商信息（状态固定为 0）
    @PostMapping
    public String createExhibitor(@RequestBody Exhibitor exhibitor) {
        exhibitor.setCreateBy("system"); // 假设创建者为 system，可根据实际需求修改
        int result = exhibitorService.createExhibitor(exhibitor);
        return result > 0 ? "新建参展商信息成功" : "新建参展商信息失败";
    }

    // 根据 exhibitor_id 修改参展商信息
    @PutMapping("/{exhibitorId}")
    public String updateExhibitor(@PathVariable Long exhibitorId, @RequestBody Exhibitor exhibitor) {
        Exhibitor existingExhibitor = exhibitorService.findById(exhibitorId);
        if (existingExhibitor == null) {
            return "参展商信息不存在";
        }
        exhibitor.setExhibitorId(exhibitorId);
        exhibitor.setUpdateBy("system"); // 假设更新者为 system，可根据实际需求修改

        // 检查有哪些字段被修改
        StringBuilder changes = new StringBuilder();
        if (!existingExhibitor.getCompanyName().equals(exhibitor.getCompanyName())) {
            changes.append("公司名称从 '").append(existingExhibitor.getCompanyName()).append("' 修改为 '").append(exhibitor.getCompanyName()).append("'; ");
        }
        if (!existingExhibitor.getContactPerson().equals(exhibitor.getContactPerson())) {
            changes.append("联系人从 '").append(existingExhibitor.getContactPerson()).append("' 修改为 '").append(exhibitor.getContactPerson()).append("'; ");
        }
        if (!existingExhibitor.getContactPhone().equals(exhibitor.getContactPhone())) {
            changes.append("联系电话从 '").append(existingExhibitor.getContactPhone()).append("' 修改为 '").append(exhibitor.getContactPhone()).append("'; ");
        }
        if (!existingExhibitor.getDescription().equals(exhibitor.getDescription())) {
            changes.append("参展商简介从 '").append(existingExhibitor.getDescription()).append("' 修改为 '").append(exhibitor.getDescription()).append("'; ");
        }
        if (exhibitor.getImage() != null && !exhibitor.getImage().equals(existingExhibitor.getImage())) {
            changes.append("图片已更新; ");
        }
        if (exhibitor.getRemark() != null && !exhibitor.getRemark().equals(existingExhibitor.getRemark())) {
            changes.append("备注从 '").append(existingExhibitor.getRemark()).append("' 修改为 '").append(exhibitor.getRemark()).append("'; ");
        }

        int result = exhibitorService.updateExhibitor(exhibitor);
        if (result > 0) {
            return changes.length() > 0 ? "修改成功，变更内容：" + changes.toString() : "修改成功，无字段变更";
        } else {
            return "修改参展商信息失败";
        }
    }
}