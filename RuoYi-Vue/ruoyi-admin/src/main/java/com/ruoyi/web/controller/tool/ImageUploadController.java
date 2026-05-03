package com.ruoyi.web.controller.tool;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/system/file")
public class ImageUploadController {

    //    private static final String UPLOAD_DIR = "uploads/";
    // 使用项目根目录下的 uploads 文件夹
    private static final String UPLOAD_DIR = System.getProperty("user.dir") + Constants.RESOURCE_PREFIX;

    @PostMapping("/upload")
    public AjaxResult handleFileUpload(@RequestParam("file") MultipartFile file) {
        String fileDirName = "ticketImg";
        if (file.isEmpty()) {
            return AjaxResult.error("上传失败");
        }

        try {
            // 获取文件名
            String fileName = file.getOriginalFilename();
            //根据功能，时间日期，文件名生成唯一文件名
            fileName = "sl_ticket_" + System.currentTimeMillis() + "_" + fileName;

            // 使用RuoYiConfig配置的路径
            String dirPath = RuoYiConfig.getProfile() + "/" + fileDirName;
            String accessPath = Constants.RESOURCE_PREFIX + "/" + fileDirName;

            // 检查并创建目录
            File directory = new File(dirPath);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // 指定文件保存路径
            File dest = new File(dirPath + "/" + fileName);
            // 如果文件存在，则删除
            if (dest.exists()) {
                dest.delete();
            }
            // 将文件保存到指定路径
            file.transferTo(dest);

            //返回图片地址 - 使用配置的资源前缀路径
            String url = accessPath + "/" + fileName;

            // 创建响应数据
            return AjaxResult.success("上传成功", url);
        } catch (IOException e) {
            e.printStackTrace();
            return AjaxResult.error("上传失败");
        }
    }

}