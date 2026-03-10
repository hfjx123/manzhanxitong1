package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.UsMessage;
import com.managementor.Anime.service.IUsMessageService;
import com.managementor.common.annotation.Log;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.common.core.page.TableDataInfo;
import com.managementor.common.enums.BusinessType;
import com.managementor.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 用户信息Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/message")
public class UsMessageController extends BaseController
{
    @Autowired
    private IUsMessageService usMessageService;

    /**
     * 查询用户信息列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:message:list')")
    @GetMapping("/list")
    public TableDataInfo list(UsMessage usMessage)
    {
        startPage();
        List<UsMessage> list = usMessageService.selectUsMessageList(usMessage);
        return getDataTable(list);
    }

    /**
     * 导出用户信息列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:message:export')")
    @Log(title = "用户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsMessage usMessage)
    {
        List<UsMessage> list = usMessageService.selectUsMessageList(usMessage);
        ExcelUtil<UsMessage> util = new ExcelUtil<UsMessage>(UsMessage.class);
        util.exportExcel(response, list, "用户信息数据");
    }

    /**
     * 获取用户信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:message:query')")
    @GetMapping(value = "/{messageId}")
    public AjaxResult getInfo(@PathVariable("messageId") Long messageId)
    {
        return success(usMessageService.selectUsMessageByMessageId(messageId));
    }

    /**
     * 新增用户信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:message:add')")
    @Log(title = "用户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsMessage usMessage)
    {
        return toAjax(usMessageService.insertUsMessage(usMessage));
    }

    /**
     * 修改用户信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:message:edit')")
    @Log(title = "用户信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsMessage usMessage)
    {
        return toAjax(usMessageService.updateUsMessage(usMessage));
    }

    /**
     * 删除用户信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:message:remove')")
    @Log(title = "用户信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{messageIds}")
    public AjaxResult remove(@PathVariable Long[] messageIds)
    {
        return toAjax(usMessageService.deleteUsMessageByMessageIds(messageIds));
    }
}
