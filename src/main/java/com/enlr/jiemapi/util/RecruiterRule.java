package com.enlr.jiemapi.util;

import com.enlr.jiemapi.dto.EmailData;
import org.springframework.stereotype.Component;

@Component
public class RecruiterRule implements EmailFilterRule {
    @Override
    public boolean matches(EmailData email) {
        String subject = email.getHeader("subject").toLowerCase();
        String body = email.getBody().toLowerCase();

        // Recruiter patterns
        return subject.contains("hiring") ||
                body.contains("discuss your background") ||
                body.contains("schedule a brief call");
    }

    @Override
    public EmailCategory getCategory() {
        return EmailCategory.RECRUITER_OUTREACH;
    }
}