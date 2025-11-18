package com.pagoda.job.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "file.upload")
public class FileUploadConfig {
    
    private String basePath;
    private String resumePath;
    private String teacherFilePath;
    private String teacherImgPath;
    
    /**
     * 파일 카테고리에 따른 업로드 경로 반환
     * @param fileCategory 파일 카테고리
     * @return 업로드 경로
     */
    public String getUploadPathByCategory(String fileCategory) {
        switch (fileCategory) {
            case "RESUME":
                return resumePath;
            case "DEGREE":
                return teacherFilePath;
            case "CERT":
                return teacherFilePath;
            case "ETC":
                return teacherFilePath;
            case "TEACHER_FILE":
                return teacherFilePath;
            case "TEACHER_IMG":
                return teacherImgPath;
            default:
                return basePath;
        }
    }
    
    /**
     * 이미지 파일인지 확인
     * @param fileName 파일명
     * @return 이미지 파일 여부
     */
    public boolean isImageFile(String fileName) {
        if (fileName == null) return false;
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
        return extension.matches("(jpg|jpeg|png|gif|bmp)");
    }
} 