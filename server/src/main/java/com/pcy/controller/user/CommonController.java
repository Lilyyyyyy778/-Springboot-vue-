package com.pcy.controller.user;

import com.pcy.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;



@RestController
@RequestMapping("/user/upload")
@Api(tags ="上传接口")
@Slf4j
public class CommonController {

    @Value("${photo.path}")
    private String basePath;

    @PostMapping
    public Result upload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("上传失败：文件为空");
        }

        //原始文件名
        String  originalFilename = file.getOriginalFilename();
//        //获取文件后缀
        // String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        //新文件名 = 时间戳+文件名+文件后缀
        String fileName = System.currentTimeMillis() + file.getOriginalFilename();
        // 拼接完整的文件路径
        Path filePath = Paths.get(basePath).resolve(fileName);

        // 创建目录（如果不存在）
        File dir = filePath.toFile().getParentFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            // 将文件保存到指定路径
            Files.copy(file.getInputStream(), filePath);
            String relativePath = "/upload/" + fileName;
            String fileUrl = "http://localhost:8081" + relativePath;
            return Result.success(fileUrl);
        } catch (IOException e) {
            log.error("上传用户头像失败->message:{}", e.getMessage());
            return Result.error("上传失败：" + e.getMessage());
        }
    }
}
