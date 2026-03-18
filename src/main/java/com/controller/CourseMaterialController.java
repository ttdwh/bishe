package com.controller;

import com.entity.CourseMaterial;
import com.service.CourseMaterialService;
import com.service.UserDownloadService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

@RestController
@RequestMapping("CourseMaterial")
public class CourseMaterialController {

    @Autowired
    private CourseMaterialService courseMaterialService;
    
    @Autowired
    private UserDownloadService userDownloadService;

    /**
     * 根据课程ID获取资料列表
     * @param courseId 课程ID
     * @return
     */
    @GetMapping("getMaterialsByCourseId")
    public Result<?> getMaterialsByCourseId(@RequestParam Integer courseId) {
        return courseMaterialService.getMaterialsByCourseId(courseId);
    }

    /**
     * 根据ID获取资料
     * @param id 资料ID
     * @return
     */
    @GetMapping("getMaterialById")
    public Result<?> getMaterialById(@RequestParam Integer id) {
        return courseMaterialService.getMaterialById(id);
    }

    /**
     * 添加资料
     * @param courseMaterial 资料信息
     * @return
     */
    @PostMapping("addMaterial")
    public Result<?> addMaterial(@RequestBody CourseMaterial courseMaterial) {
        return courseMaterialService.addMaterial(courseMaterial);
    }

    /**
     * 更新资料
     * @param courseMaterial 资料信息
     * @return
     */
    @PostMapping("updateMaterial")
    public Result<?> updateMaterial(@RequestBody CourseMaterial courseMaterial) {
        return courseMaterialService.updateMaterial(courseMaterial);
    }

    /**
     * 删除资料
     * @param params 参数对象
     * @return
     */
    @PostMapping("deleteMaterial")
    public Result<?> deleteMaterial(@RequestBody Map<String, Integer> params) {
        Integer id = params.get("id");
        return courseMaterialService.deleteMaterial(id);
    }

    /**
     * 下载资料
     * @param id 资料ID
     * @param userId 用户ID
     * @param response 响应对象
     */
    @GetMapping("download")
    public void downloadMaterial(@RequestParam Integer id, @RequestParam(required = false) Integer userId, HttpServletResponse response) {
        System.out.println("下载资料");
        try {
            // 获取资料信息
            CourseMaterial material = courseMaterialService.getMaterialForDownload(id);
            if (material == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "资料不存在");
                return;
            }

            // 记录下载
            if (userId != null) {
                userDownloadService.addDownloadRecord(userId, id);
                System.out.println("记录下载: user_id=" + userId + ", material_id=" + id);
            }

            // 设置响应头
            response.setContentType("application/octet-stream");
            try {
                String encodedFileName = java.net.URLEncoder.encode(material.getName(), "UTF-8");
                response.setHeader("Content-Disposition", "attachment; filename=" + encodedFileName);
            } catch (java.io.UnsupportedEncodingException e) {
                e.printStackTrace();
                response.setHeader("Content-Disposition", "attachment; filename=material.pdf");
            }

            // 从fileUrl下载文件
            URL url = new URL(material.getFileUrl());
            URLConnection connection = url.openConnection();
            InputStream in = null;
            OutputStream out = null;
            boolean clientDisconnected = false;
            try {
                in = connection.getInputStream();
                out = response.getOutputStream();
                byte[] buffer = new byte[1024];
                int len;
                while ((len = in.read(buffer)) > 0) {
                    try {
                        out.write(buffer, 0, len);
                        out.flush(); // 及时刷新缓冲区
                    } catch (IOException e) {
                        // 客户端中断连接，忽略异常
                        System.out.println("客户端中断下载连接");
                        clientDisconnected = true;
                        break;
                    }
                }
            } catch (IOException e) {
                // 处理其他IO异常
                if (!clientDisconnected) {
                    System.out.println("下载过程中发生IO异常: " + e.getMessage());
                }
            } finally {
                // 手动关闭资源，避免try-with-resources在客户端中断时的二次异常
                try {
                    if (out != null) {
                        out.close();
                    }
                } catch (IOException e) {
                    // 忽略关闭时的异常
                }
                try {
                    if (in != null) {
                        in.close();
                    }
                } catch (IOException e) {
                    // 忽略关闭时的异常
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "下载失败");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}