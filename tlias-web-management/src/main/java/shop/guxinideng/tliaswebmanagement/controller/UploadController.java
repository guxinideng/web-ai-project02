package shop.guxinideng.tliaswebmanagement.controller;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import shop.guxinideng.tliaswebmanagement.pojo.Result;
import shop.guxinideng.tliaswebmanagement.utils.AliyunOssOperator;

import java.io.File;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/upload")
public class UploadController {
    @Autowired
    private AliyunOssOperator aliyunOssOperator;
    @PostMapping
    public Result upload(MultipartFile file)throws Exception{
        log.info("文件名：{}",file.getOriginalFilename());
        String url = aliyunOssOperator.upload(file.getBytes(), file.getOriginalFilename());
        return Result.success(url);
    }
}
