package com.enlr.jiemapi.util;

import com.enlr.jiemapi.dto.EmailData;
import org.springframework.stereotype.Component;

@Component
public class JobListingRule implements EmailFilterRule {
    @Override
    public boolean matches(EmailData email) {
        String fromHeader = email.getHeader("from").toLowerCase();
        String body = email.getBody().toLowerCase();

        // Check for specific trusted job sites or structural indicators
        boolean fromJobSite = fromHeader.contains("linkedin.com") ||
                fromHeader.contains("indeed.com") ||
                fromHeader.contains("glassdoor.com");

        boolean containsJobAlertText = body.contains("new job alerts") ||
                body.contains("view job posting");

        return fromJobSite || containsJobAlertText;
    }

    @Override
    public EmailCategory getCategory() {
        return EmailCategory.JOB_BOARD_LISTING;
    }
}