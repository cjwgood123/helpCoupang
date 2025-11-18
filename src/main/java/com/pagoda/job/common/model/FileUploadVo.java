package com.pagoda.job.common.model;

import lombok.Data;

@Data
public class FileUploadVo {
    private String fileName;
    private String originalFileName;
    private String filePath;
    private long fileSize;
    private String contentType;
    private String uploadDate;
    private String FileUploadMenu;
}