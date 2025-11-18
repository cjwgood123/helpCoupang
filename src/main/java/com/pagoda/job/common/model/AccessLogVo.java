package com.pagoda.job.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigInteger;

@Data
@AllArgsConstructor
public class AccessLogVo {

    private BigInteger accessId;
    private String systemCd;
    private String domain;
    private String url;
    private String targetId;
    private String userIp;
    private String userAgent;
    private String params;
    private String comKey;
    private String userId;
    private String mId;
    private String errorMsg;
    private double workingTime;
    private double reqTime;

}
