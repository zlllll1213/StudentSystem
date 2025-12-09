package com.example.student.controller;

import com.example.student.common.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Value;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/file")
public class FileController {
    @Value("${file.upload-path:./uploads}")
    private String uploadPath;

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam MultipartFile file){
        if(file.isEmpty()) return Result.error("文件为空");
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + suffix;

        File dest = new File(uploadPath +  newFileName);
        if(!dest.getParentFile().exists()){
            dest.getParentFile().mkdirs();
        }

        try {
            file.transferTo(dest);
            //返回可访问的 URL 路径
            return Result.success("https://localhost:8080/files/" + newFileName);
        } catch (IOException e) {
            return Result.error("上传失败："+e.getMessage());
        }
    }
}
