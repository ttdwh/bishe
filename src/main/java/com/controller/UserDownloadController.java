package com.controller;

import com.entity.UserDownload;
import com.service.UserDownloadService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/UserDownload")
public class UserDownloadController {

    @Autowired
    private UserDownloadService userDownloadService;

    /**
     * 获取用户下载记录
     * @param userId 用户ID
     * @return 下载记录列表
     */
    @GetMapping("getUserDownloads")
    public Result<List<UserDownload>> getUserDownloads(@RequestParam Integer userId) {
        try {
            List<UserDownload> downloads = userDownloadService.getUserDownloads(userId);
            return Result.success(downloads);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.fail("获取下载记录失败");
        }
    }

    /**
     * 添加下载记录
     * @param userId 用户ID
     * @param materialId 资料ID
     * @return 是否成功
     */
    @PostMapping("addDownloadRecord")
    public Result<Boolean> addDownloadRecord(@RequestParam Integer userId, @RequestParam Integer materialId) {
        try {
            boolean success = userDownloadService.addDownloadRecord(userId, materialId);
            return Result.success(success);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.fail("添加下载记录失败");
        }
    }
}
