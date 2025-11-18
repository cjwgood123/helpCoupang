package com.pagoda.job.main.service;

import com.pagoda.job.main.mapper.MainMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class MainService {

    private final MainMapper mainMapper;

    // 기본 서비스 메서드들만 유지
}
