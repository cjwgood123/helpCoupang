package com.pagoda.job.user.mapper;

import com.pagoda.job.user.model.UserVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    void insertUser2(UserVo userVo);

    void insertUserTrainerKey(UserVo userVo);

    UserVo findByAid(String aId);

    UserVo login(UserVo userVo);

    String findByEncEmail(UserVo userVo);

    UserVo findByEmail(String email);

    UserVo checkPhone(String phone);

    String findByEncUserTel(UserVo userVo);

    UserVo findPasswordByParam(UserVo userVo);

    void updatePasssword(UserVo userVo);

    void modifyPasssword(UserVo userVo);

    Long findTrainerKey(String userEmail);

    UserVo findByTrainerKey(UserVo userVo);

    Integer modifyPersonalInfoTemp(UserVo userVo);

    Integer modifyPersonalInfoMst(UserVo userVo);

    Integer withDrawYnByTrainerKey(String aId);

    // t_admin에서 TRAINER_KEY 조회
    Long findTrainerKeyFromAdmin(String email);
}
