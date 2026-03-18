package com.mapper;

import com.entity.UserDownload;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface UserDownloadMapper {
    /**
     * 保存下载记录
     * @param userDownload 下载记录
     * @return 影响行数
     */
    int save(UserDownload userDownload);

    /**
     * 根据用户ID获取下载记录
     * @param userId 用户ID
     * @return 下载记录列表
     */
    List<UserDownload> getByUserId(Integer userId);
}
