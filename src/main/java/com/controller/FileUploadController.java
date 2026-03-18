package com.controller;

import com.service.MinioService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * 文件上传控制器
 */
@RestController
@RequestMapping("/upload")
public class FileUploadController {

    @Autowired
    private MinioService minioService;

    /**
     * 上传单个文件到 MinIO
     * @param file 文件
     * @return 文件的访问 URL
     */
    @PostMapping("/file")
    public Result<?> uploadFile(@RequestParam("file") MultipartFile file) {
        System.out.println("收到文件上传请求");
        try {
            if (file.isEmpty()) {
                System.out.println("文件为空");
                return Result.error("文件为空");
            }
            System.out.println("文件名: " + file.getOriginalFilename());
            System.out.println("文件大小: " + file.getSize());
            System.out.println("文件类型: " + file.getContentType());
            
            String url = minioService.uploadFile(file);
            System.out.println("文件上传成功, URL: " + url);
            return Result.success(url);
        } catch (Exception e) {
            System.err.println("文件上传失败: " + e.getMessage());
            e.printStackTrace();
            return Result.error("上传失败：" + e.getMessage());
        }
    }

    /**
     * 批量上传文件到 MinIO
     * @param files 文件列表
     * @return 文件的访问 URL 列表
     */
    @PostMapping("/files")
    public Result<?> uploadFiles(@RequestParam("files") List<MultipartFile> files) {
        try {
            if (files == null || files.isEmpty()) {
                return Result.error("文件列表为空");
            }
            
            List<String> urls = new ArrayList<>();
            for (MultipartFile file : files) {
                if (!file.isEmpty()) {
                    String url = minioService.uploadFile(file);
                    urls.add(url);
                }
            }
            return Result.success(urls);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("上传失败：" + e.getMessage());
        }
    }
}
