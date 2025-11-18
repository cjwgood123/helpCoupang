package com.pagoda.job.user.service;
import com.pagoda.job.user.mapper.UserMapper;
import com.pagoda.job.user.model.UserVo;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final HttpSession httpSession;

    //회원가입
    @Transactional(rollbackFor = Exception.class)
    public void insertUser(UserVo uservo) {
        try {
            if (uservo != null) {
                uservo.setEncPwdNew(passwordEncoder.encode(uservo.getEncPwdNew()));
                userMapper.insertUser2(uservo);
                //회원가입 완료 이후 ,  해당 계정에 대한 TrainerKey 생성 ,1
                userMapper.insertUserTrainerKey(uservo);
            }
        } catch (Exception e) {
            System.out.println("err:" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    @Transactional(readOnly = true)
    public String findIdByParam(UserVo uservo) {
        String aId = "";
        try {
            //이름  + 휴대폰 번호 찾기  
            if (!"".equals(uservo.getEncUserTel()) && uservo.getEncUserTel() != null) {
                aId = userMapper.findByEncUserTel(uservo);
                return aId;
                //이름  + 이메일 주소로 찾기
            } else {
                aId = userMapper.findByEncEmail(uservo);
                return aId;
            }
        } catch (Exception e) {
            System.out.println("Duplication DB err:" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Transactional(readOnly = true)
    public Boolean findPasswordByParam(UserVo uservo) {
        try {
            if (userMapper.findPasswordByParam(uservo) != null) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            System.out.println("error" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean updatePassword(UserVo uservo) {
        //구 pw
        UserVo validateVo = userMapper.findByAid(uservo.getAId());

        String beforePwd = validateVo.getEncPwdNew();
        String newPwd = uservo.getEncPwdNew();

        // 새 비밀번호를 암호화
        String newPwdEncoded = passwordEncoder.encode(newPwd);
        
        // 암호화된 새 비밀번호가 기존 비밀번호와 같은지 확인
        if (passwordEncoder.matches(newPwd, beforePwd)) {
            return false;
        } else {
            System.out.println("passwordUpdate Success");
            uservo.setEncPwdNew(newPwdEncoded);
            userMapper.updatePasssword(uservo);
            return true;
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public int modifyPassword(UserVo uservo) {
        UserVo validateVo = userMapper.findByAid(uservo.getAId());
        String beforePwd = validateVo.getEncPwdNew();

        // 현재 비밀번호 (raw) 검증
        if (!passwordEncoder.matches(uservo.getOldPassword(), beforePwd)) {
            return -1; // 현재 비밀번호 틀림
        }
        // 새 비밀번호 (raw)를 인코딩
        String newPwdEncoded = passwordEncoder.encode(uservo.getEncPwdNew());
        // 이전 비밀번호와 같으면 변경 불가
        if (passwordEncoder.matches(uservo.getEncPwdNew(), beforePwd)) {
            return 0;
        }
        uservo.setEncPwdNew(newPwdEncoded);
        userMapper.modifyPasssword(uservo);
        System.out.println("passwordUpdate Success");
        return 1;
    }

    @Transactional(readOnly = true)
    public Boolean checkUseId(String checkId) {
        UserVo validateVo = userMapper.findByAid(checkId);
        if (validateVo != null) {
            return false;
        } else {
            return true;
        }
    }

    @Transactional(readOnly = true)
    public UserVo checkEmail(String email) {
        try {
            UserVo validateVo = userMapper.findByEmail(email);

            if (validateVo != null) {
                return validateVo;
            } else {
                System.out.println("i can Return Null ! ");
                return null;
            }
        } catch (Exception e) {
            System.out.println("checkEmail:" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Transactional(readOnly = true)
    public UserVo checkPhone(String phone) {
        try {
            UserVo validateVo = userMapper.checkPhone(phone);

            if (validateVo != null) {
                return validateVo;
            } else {
                System.out.println("enable phone number");
                return null;
            }
        } catch (Exception e) {
            System.out.println("checkEmail:" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Transactional(readOnly = true)
    public boolean checkPassword(String userId, String inputPassword) {
        // 1. DB에서 userId로 유저 정보 조회
        UserVo user = userMapper.findByAid(userId);

        if (user == null) {
            return false; // 유저 없으면 false
        }

        String dbPassword = user.getEncPwdNew(); // DB에 저장된 암호화된 비밀번호

        // 2. 입력한 비밀번호랑 비교 (평문과 , 암호화된 pw 비교 passwordEncoder 제공)
        return passwordEncoder.matches(inputPassword, dbPassword);
    }

    @Transactional(readOnly = true)
    public UserVo findByTrainerKey(UserVo uservo) {
        try {
            return userMapper.findByTrainerKey(uservo);
        } catch (Exception e) {
            System.out.println("findByTrainerKey:" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /*
                Mst -> T_admin Table도 업데이트 해줘야함. 이유는  회원가입시 -> T_admin 로그인 Table에 insert 후 , T_FIELD_TRAINER_TMP 에 insert 하며 고유키를  생성 .
                TrainerKey 고유키를 생성하며 , T_admin 에 존재하는 핸드폰번호 , 이메일 등을 데이터 insert 진행
                고로 잡파고다의 이메일은 T_admin 과 T_FIELD_TRAINER_TMP 의 이메일 정보는 항시 같아야함.  로그인시 userDetailService 에서 T_admin 에서의 로그인 정보를 가져와 ,
                T_admin 의 고유키인 , E_mail을 통해 -> T_FIELD_TRAINER_TMP 의 데이터를 조회하여 TrainerKey 를 가져와 설정하기때문.
                만약 위 방법을 바꾸려면 T_FIELD_TRAINER_TMP 에  로그인 아이디 컬럼이 존재해야 할것으로 보임.
    * */
    @Transactional(rollbackFor = Exception.class)
    public boolean modifyPersonInfo(UserVo userVo) {
        try {
            int updatedTemp = userMapper.modifyPersonalInfoTemp(userVo);
            int updatedMaster = userMapper.modifyPersonalInfoMst(userVo);

            if (updatedTemp + updatedMaster > 0) {
                // 세션 가져오기 (현재 잡파고다에서 key 값은  email 뿐이여서  프로필 수정시 , T_admin 의 Email 을 통해 ,  Temp 에서 조회하기 때문에 , 세션과 항상 일치해야함.
                ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
                HttpSession session = attr.getRequest().getSession();
                // 세션 값 변경
                String newEmail = userVo.getModifyEmail();
                if (newEmail != null && !newEmail.isBlank()) {
                    session.setAttribute("loginEmail", newEmail);
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println("updateSupplyListInfo Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    //회원탈퇴
    @Transactional(rollbackFor = Exception.class)
    public int withdraw(String aId) {
        try{
            int delYnCnt = userMapper.withDrawYnByTrainerKey(aId);
            return delYnCnt;
        } catch (Exception e) {
            System.out.println( "aId : " + aId  +  "e.message : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}

