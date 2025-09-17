package com.itxianyao.controller;

import com.itxianyao.pojo.Result;
import com.itxianyao.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class UploadController {
    private final AliyunOSSOperator aliyunOSSOperator;

    public UploadController(AliyunOSSOperator aliyunOSSOperator) {
        this.aliyunOSSOperator = aliyunOSSOperator;
    }
    /**
     * 本地磁盘存储文件
     * @param name
     * @param age
     * @param file
     * @return
     */
//    @PostMapping("/upload")
//    public Result upload(String name , Integer age, MultipartFile file ) throws IOException {
//    log.info("文件名：{}，文件大小：{}，文件类型：{}");
//    String originalFilename = file.getOriginalFilename();
//    String extension= originalFilename.substring(originalFilename.lastIndexOf("."));
//    String newFileName= UUID.randomUUID().toString()+extension;
//    file.transferTo(new File("D:/images/"+newFileName));
//    return Result.success();
//    }

    /**
     * 阿里云存储文件
     */
    @PostMapping("/upload")
    public Result upload( MultipartFile file ) throws Exception {
        log.info("文件上:{}",file.getOriginalFilename());
        String url=aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
        log.info("文件上传oss,url:{}",url);
        return Result.success(url);
    }
}
