package com.pagoda.job.common.util;

import com.pagoda.job.common.model.FileUploadVo;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class FileUploadUtil {

    private static final long DEFAULT_MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB
    private static final List<String> DEFAULT_ALLOWED_EXTENSIONS = Arrays.asList("pdf", "xlsx", "xls", "docx", "doc", "zip", "png", "jpg", "jpeg", "gif", "bmp");
    
    // 이미지 파일 확장자
    private static final List<String> IMAGE_EXTENSIONS = Arrays.asList("png", "jpg", "jpeg", "gif", "bmp");
    
    // 문서 파일 확장자
    private static final List<String> DOCUMENT_EXTENSIONS = Arrays.asList("pdf", "xlsx", "xls", "docx", "doc");

    //파라메터로  파일업로드 경로 , 해당 MultipartFile 전달
    public static FileUploadVo uploadFile(String uploadDir, MultipartFile file) throws IOException {
        return uploadFile(uploadDir, file, DEFAULT_MAX_FILE_SIZE, DEFAULT_ALLOWED_EXTENSIONS);
    }
    //추후 validation 로직 실행
    public static FileUploadVo uploadFile(String uploadDir, MultipartFile file, long maxFileSize, List<String> allowedExtensions) throws IOException {
        System.out.println("=== FileUploadUtil.uploadFile 시작 ===");
        System.out.println("업로드 디렉토리: " + uploadDir);
        System.out.println("파일명: " + file.getOriginalFilename());
        System.out.println("파일크기: " + file.getSize());
        System.out.println("최대 허용 크기: " + maxFileSize);
        System.out.println("허용 확장자: " + allowedExtensions);
        
        if (file.isEmpty()) {
            System.out.println("파일이 비어있습니다.");
            throw new IllegalArgumentException("File is null.");
        }
        FileUploadVo fileUploadVo = new FileUploadVo();

        String fileName = file.getOriginalFilename();
        if (fileName == null || fileName.contains("..")) {
            System.out.println("유효하지 않은 파일명: " + fileName);
            throw new IllegalArgumentException("유효하지 않은 파일명입니다.");
        }

        String fileExtension = getFileExtension(fileName);
        System.out.println("파일 확장자: " + fileExtension);
        if (!allowedExtensions.contains(fileExtension)) {
            System.out.println("허용되지 않는 확장자: " + fileExtension);
            throw new IllegalArgumentException("허용되지 않는 파일 형식입니다.");
        }

        if (file.getSize() > maxFileSize) {
            System.out.println("파일 크기 초과: " + file.getSize() + " > " + maxFileSize);
            throw new IllegalArgumentException("파일 크기가 허용된 최대 크기를 초과합니다.");
        }
        
        //고유명 파일 생성
        String uniqueFileName = UUID.randomUUID().toString() + "." + fileExtension;
        Path uploadPath = Paths.get(uploadDir);
        System.out.println("업로드 경로: " + uploadPath.toAbsolutePath());
        
        //uploadPath가 없으면 , 신규로 생성 ( 추후 신규 디렉토리 분리 및 관리를 위해 처리 )
        if (!Files.exists(uploadPath)) {
            System.out.println("디렉토리 생성: " + uploadPath);
            Files.createDirectories(uploadPath);
        }
        
        //파일저장
        Path filePath = uploadPath.resolve(uniqueFileName);
        System.out.println("파일 저장 경로: " + filePath.toAbsolutePath());
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("파일 저장 완료");

         //Dto , 및 DB 저장을 위해 설정
        fileUploadVo.setFileSize(file.getSize());
        fileUploadVo.setUploadDate("today");
        // DB에는 실제 파일 시스템 경로를 저장 (웹 경로 변환하지 않음)
        fileUploadVo.setFilePath(uploadDir);
        System.out.println("원본 경로: " + uploadDir);
        System.out.println("DB 저장 경로: " + uploadDir);
        fileUploadVo.setOriginalFileName(fileName);
        fileUploadVo.setFileUploadMenu(uniqueFileName);
        fileUploadVo.setFileName(fileName);

        System.out.println("=== FileUploadUtil.uploadFile 완료 ===");
        return fileUploadVo;
    }

    private static String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    }
    
    /**
     * 파일이 이미지인지 확인
     */
    public static boolean isImageFile(String fileName) {
        String extension = getFileExtension(fileName);
        return IMAGE_EXTENSIONS.contains(extension);
    }
    
    /**
     * 파일이 문서인지 확인
     */
    public static boolean isDocumentFile(String fileName) {
        String extension = getFileExtension(fileName);
        return DOCUMENT_EXTENSIONS.contains(extension);
    }
    
    /**
     * 절대 경로를 웹 접근용 상대 경로로 변환
     */
    private static String convertToWebPath(String absolutePath) {
        System.out.println("convertToWebPath 입력: " + absolutePath);
        
        // 개발서버 경로를 웹 경로로 변환
        if (absolutePath.startsWith("/www/htdocs/NFS/b2b_npagoda/files/upload/")) {
            String webPath = absolutePath.replace("/www/htdocs/NFS/b2b_npagoda/files/upload/", "/upload/");
            System.out.println("변환된 웹 경로: " + webPath);
            return webPath;
        }
        // 로컬 경로는 그대로 유지
        System.out.println("변환 없음 (로컬 경로): " + absolutePath);
        return absolutePath;
    }
}
