package com.pagoda.job.common.config;

import com.pagoda.job.user.mapper.UserMapper;
import com.pagoda.job.user.model.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserMapper userMapper;

    @Autowired
    public UserDetailsServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String aId) throws UsernameNotFoundException {
        //지금은 username으로만 로그인하고있으니까 추후에 파라메터 추가하면 될것.
        UserVo user = userMapper.findByAid(aId);

        if (user == null) {
            System.out.println("UserId is null");
            throw new UsernameNotFoundException(" UserId is null : " + aId);
        }else {
            // CustomUserDetail  커스텀을 만들어서 세팅하거나 Vo를 추후에는 변경해야겠다..
            user.setUsername(user.getAId());
            user.setPassword(user.getEncPwdNew());
            user.setEncEmail(user.getEncEmail());
            user.setTrainerKey(userMapper.findTrainerKey(user.getEncEmail()));

            // t_admin에서 TRAINER_KEY가 존재하는지 확인 (A_ID로 조회)
            Long adminTrainerKey = userMapper.findTrainerKeyFromAdmin(user.getAId());
            System.out.println("=== Debug: UserDetailsServiceImpl ===");
            System.out.println("user.getAId(): " + user.getAId());
            System.out.println("user.getEncEmail(): " + user.getEncEmail());
            System.out.println("adminTrainerKey: " + adminTrainerKey);
            if (adminTrainerKey != null) {
                user.setExistingUser(true);
                user.setTrainerKey(adminTrainerKey); // 기존회원이면 t_admin의 trainerKey로 세팅
                System.out.println("기존회원으로 설정됨. trainerKey: " + user.getTrainerKey());
            } else {
                user.setExistingUser(false);
                System.out.println("신규회원으로 설정됨");
            }

        }
        System.out.println("Success Login :)");

        return new CustomUserDetails(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                user.getEncEmail(),
                user.getNm(), // ✅ 이름 추가
                user.getTrainerKey(), // 여기 OK
                user.isExistingUser(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
        );
    }
}