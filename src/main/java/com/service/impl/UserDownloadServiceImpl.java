package com.service.impl;

import com.entity.UserDownload;
import com.mapper.UserDownloadMapper;
import com.service.UserDownloadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDownloadServiceImpl implements UserDownloadService {

    @Autowired
    private UserDownloadMapper userDownloadMapper;

    @Override
    public boolean addDownloadRecord(Integer userId, Integer materialId) {
        UserDownload userDownload = new UserDownload();
        userDownload.setUserId(userId);
        userDownload.setMaterialId(materialId);
        int result = userDownloadMapper.save(userDownload);
        return result > 0;
    }

    @Override
    public List<UserDownload> getUserDownloads(Integer userId) {
        return userDownloadMapper.getByUserId(userId);
    }
}
