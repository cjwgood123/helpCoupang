package com.pagoda.job.common.util;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.transaction.annotation.Transactional;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;


@Service
public class EmailService {

    @Autowired
    private  JavaMailSender mailSender;
    @Autowired
    private SpringTemplateEngine templateEngine;

    @Transactional(rollbackFor = Exception.class)
    public void sendEmail(String to, String code) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        Context context = new Context();
        context.setVariable("code", code);
        String htmlContent = templateEngine.process("email/emailform", context);
        helper.setFrom("support@npagoda.com");
        helper.setTo(to);
        helper.setSubject("[잡파고다] 이메일 인증번호가 도착하였습니다" );
        helper.setText(htmlContent, true); // true는 HTML 형식을 의미합니다
        mailSender.send(message);
        System.out.println("Mail Send to :  " +  to + "coode "  + code );
     }
}
