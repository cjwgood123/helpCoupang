package com.pagoda.job.user.controller;

import com.pagoda.job.common.util.EmailService;
import com.pagoda.job.common.util.MaskingUtil;
import com.pagoda.job.common.util.VerificationCodeGenerator;
import com.pagoda.job.user.model.UserVo;
import com.pagoda.job.user.service.UserService;
import jakarta.mail.Session;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/{locale}/user")
public class UserController {

    private final UserService userService;
    @Autowired
    private EmailService emailService;

    /**
     * 본인인증
     * @param locale
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
    @RequestMapping(value = { "/authUser" })
    public ModelAndView authUser(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/user/authUser");
        return mv;
    }

    /**
     * 약관동의
     * @param locale
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
    @RequestMapping(value = { "/agreeRule" })
    public ModelAndView agreeRule(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/user/agreeRule");
        return mv;
    }

    /**
     * 회원가입 페이지
     * @param locale 언어 설정
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return 회원가입 페이지
     * @throws Exception 예외 발생 시
     */
    @RequestMapping(value = { "/register" })
    public ModelAndView register2(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/user/register");
        return mv;
    }

    /**
     * 회원가입 처리
     * @param userVo 사용자 정보 객체
     * @param locale 언어 설정
     * @return 가입완료 페이지
     */
    @PostMapping("/register")
    public ModelAndView logintest(UserVo userVo ,@PathVariable String locale) {
        ModelAndView mv = new ModelAndView();
        //회원가입
        try{
            userService.insertUser(userVo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        mv.setViewName("views/"+locale+"/user/completeRegister");
        return mv;
    }

    /**
     * 가입완료 페이지
     * @param locale 언어 설정
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return 가입완료 페이지
     * @throws Exception 예외 발생 시
     */
    @RequestMapping(value = { "/completeRegister" })
    public ModelAndView completeRegister(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/user/completeRegister");
        return mv;
    }

    /**
     *  id , password 찾기  페이지
     * @param locale
     * @return
     * @throws Exception
     */
    @RequestMapping(value = { "/searchIdPw" })
    public ModelAndView searchIdPw(@PathVariable String locale ) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/user/searchIdPw");
        return mv;
    }

    /**
     * ID 찾기 처리 (휴대폰번호로)
     * @param locale 언어 설정
     * @param userVo 사용자 정보 객체
     * @return ID 찾기 결과
     * @throws Exception 예외 발생 시
     */
    @PostMapping(value = { "/findIdByParam" })
    public ResponseEntity findIdByPhone(@PathVariable String locale,  UserVo userVo) throws Exception {
        Map<String,Object> response = new HashMap<>();

        try{
            String aId =  userService.findIdByParam(userVo);
            String mskaId = MaskingUtil.maskMiddleThree(aId);

            if(aId != null) {
                response.put("success",true);
                response.put("message",false);
                response.put("aId", mskaId);
                return ResponseEntity.ok(response);
            }else{
                response.put("success",false);
                response.put("notFound",true);
                return ResponseEntity.ok(response);
            }

        } catch (Exception e) {
            response.put("success",false);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }

    }

    /**
     * 비밀번호 찾기 처리
     * @param locale 언어 설정
     * @param userVo 사용자 정보 객체
     * @return 비밀번호 찾기 결과
     * @throws Exception 예외 발생 시
     */
    @PostMapping(value = { "/findPasswordByParam" })
    public ResponseEntity findPasswordbyParam(@PathVariable String locale,  UserVo userVo) throws Exception {
        Map<String,Object> response = new HashMap<>();
        try{
            Boolean  flag = userService.findPasswordByParam(userVo);
            if(flag) {
                response.put("success",true);
                return ResponseEntity.ok(response);
            }else{
                response.put("success",false);
                response.put("notFound",true);
                return ResponseEntity.ok(response);
            }

        } catch (Exception e) {
            response.put("success",false);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }

    }
    /**
     *  password  찾기  Ajax 후 password update 팝업
     * @param locale
     * @return
     * @throws Exception
     */

    @PostMapping(value = { "/updatePassword" })
    public ResponseEntity updatePassword(@PathVariable String locale,  UserVo userVo, HttpSession session ) throws Exception {
        boolean flag = false;
        Map<String,Object> response = new HashMap<>();

        try{
            flag = userService.updatePassword(userVo);
            if(flag){
                // 비밀번호 변경 성공 시 세션 무효화
                session.invalidate();
                response.put("success",true);
                return ResponseEntity.ok(response);
            }else{
                //사용자를 찾을수 없는 경우는 존재하지 않긴 함.;;
                System.out.println("same password err");
                response.put("success",false);
                response.put("notFound",true);
                return ResponseEntity.ok(response);
            }
        } catch (Exception e) {
            System.out.println("password update , err : "+e.getMessage());
            throw new RuntimeException(e);
        }

    }

    @PostMapping(value = { "/modifyPassword" })
    public ResponseEntity<Map<String, Object>> modifyPassword(@PathVariable String locale, UserVo userVo, HttpSession session) throws Exception {
        Map<String, Object> response = new HashMap<>();

        try {
            int flag = userService.modifyPassword(userVo);
            switch (flag) {
                case 1: // 성공
                    // 비밀번호 변경 성공 시 세션 무효화
                    session.invalidate();
                    response.put("success", true);
                    response.put("code", 1);
                    break;
                case 0: // 이전 비밀번호와 동일
                    response.put("success", false);
                    response.put("code", 0);
                    response.put("message", "기존 비밀번호와 동일합니다.");
                    break;
                case -1: // 현재 비밀번호가 틀림
                    response.put("success", false);
                    response.put("code", -1);
                    response.put("message", "현재 비밀번호가 올바르지 않습니다.");
                    break;
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.out.println("password update err: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     *   회원가입 중 id 탭 체크 ajax
     * @param
     * @return
     * @throws Exception
     */

    @PostMapping(value = "/findIdLive")
    public ResponseEntity<?> findIdLive(@RequestBody Map<String, String> requestBody) throws Exception {
        String aId = requestBody.get("aId");
        System.out.println("param aId: " + aId);
        Map<String, Object> response = new HashMap<>();

        boolean flag = userService.checkUseId(aId);
        if(flag) {
            response.put("success",true);
        }else{
            response.put("success",false);
        }

        return ResponseEntity.ok(response);
    }

    /**
     *   회원가입중 , 이메일 사용 유무 체크
     * @param
     * @return  id
     * @throws Exception
     */

    @PostMapping(value = "/findEmailLive")
    public ResponseEntity<?> findEmailLive(@RequestBody Map<String, String> requestBody , HttpSession session) throws Exception {
        String encEmail = requestBody.get("encEmail");
        Map<String, Object> response = new HashMap<>();
        String randomcode = VerificationCodeGenerator.generateVerificationCode(5);
        try{
            UserVo userVo = userService.checkEmail(encEmail);
            if(userVo != null) {
                String maskingId = MaskingUtil.maskMiddleThree(userVo.getAId());
                response.put("aId",maskingId);
                response.put("success",false);
            }else{
                emailService.sendEmail(encEmail, randomcode);
                session.setAttribute("randomcode"  , randomcode);
                response.put("success",true);
            }
        } catch (Exception e) {
            System.out.println("mail Erropr ::"+e.getMessage());
            throw new RuntimeException(e);
        }


        return ResponseEntity.ok(response);
    }
    /**
     *   회원가입중 , 이메일 사용 유무 체크
     * @param
     * @return  id
     * @throws Exception
     */

    @PostMapping(value = "/checkRandomCode")
    public ResponseEntity<?> checkRandomCode(@RequestBody Map<String, String> requestBody , HttpSession session) throws Exception {
        //param
        String authCode = requestBody.get("authCode");
        //session code
        String randomCode = (String) session.getAttribute("randomcode");
        System.out.println("param : " + authCode + "session cdode " + randomCode);

        Map<String, Object> response = new HashMap<>();

        // 입력된 인증번호와 비교
        if (authCode.equals(randomCode)) {
            response.put("result", "success");
        } else {
            response.put("result", "fail");
        }

        return ResponseEntity.ok(response);
    }
    @PostMapping(value = "/checkPhone")
    public ResponseEntity<?> checkPhone(@RequestBody Map<String, String> requestBody , HttpSession session) throws Exception {
        //param

        String authCode = requestBody.get("encUserTel");
        Map<String,Object> response = new HashMap<>();
        try {
            UserVo userVo = userService.checkPhone(authCode);
            if(userVo != null) {

                String maskingId = MaskingUtil.maskMiddleThree(userVo.getAId());
                response.put("aId",maskingId);
                response.put("success",false);
            }else{
                response.put("success",true);
            }
        } catch (Exception e) {
            System.out.println("phone err : "+e.getMessage());
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(response);
    }
}
