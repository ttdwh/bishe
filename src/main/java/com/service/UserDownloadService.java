package com.service;

import com.entity.UserDownload;
import java.util.List;

public interface UserDownloadService {
    /**
     * 添加下载记录
     * @param userId 用户ID
     * @param materialId 资料ID
     * @return 是否成功
     */
    boolean addDownloadRecord(Integer userId, Integer materialId);

    /**
     * 获取用户下载记录
     * @param userId 用户ID
     * @return 下载记录列表
     */
    List<UserDownload> getUserDownloads(Integer userId);
}
