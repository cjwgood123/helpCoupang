package com.pagoda.job.user.model;

import com.pagoda.job.common.model.FileUploadVo;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UserVo   {
 private Long id;
 private Long trainerKey;

 private String username;
 private String email;
 private String password;




//연동용 컬럼
 private String nm;
 private String encBirth;
 private String aId;

 //pw 변경용
 private String oldPassword;
 private String encPwdNew;

 private String encEmail;
 private String encUserTel;
 private String roleCd;
 private MultipartFile file;
 private FileUploadVo fileUploadVo;
 private int seqKey;

 //TT_FIELD_TRAINER
 private String trainerNm;
 private String birthYyyyMmDd;
 private String userTel;


 //Validation 용 Param Email (T_admin ,temp 공용)
 private String originEmail;
 private String modifyEmail;

 // 기존회원 여부
 private boolean existingUser;
 }

