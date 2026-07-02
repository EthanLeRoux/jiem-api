package com.enlr.jiemapi.util;

import com.enlr.jiemapi.models.User;
import com.enlr.jiemapi.repositories.FirebaseRepository;
import com.enlr.jiemapi.util.EmailCategory;
import com.enlr.jiemapi.dto.EmailData;
import com.enlr.jiemapi.models.EmailLog;
import com.enlr.jiemapi.repositories.FirebaseRepository;
import com.enlr.jiemapi.util.EmailFilterRule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailProcessor {

    @Autowired
    private EmailFetchService fetchService;

    @Autowired
    private List<EmailFilterRule> filteringRules;

    @Autowired
    private FirebaseRepository<User> emailRepository; // 1. Added database repository

    public void processJobEmails() {
        try {
            // Fetch only matching metadata summaries via Google server-side queries
            List<EmailData> rawEmails = fetchService.fetchEmailsWithQuery(
                    "(subject:hiring OR \"job alert\" OR recruiter)"
            );

            for (EmailData email : rawEmails) {

                // 2. Compliance Check: Skip if this individual Message ID was already handled
                if (emailRepository.existsById(email.getId())) {
                    continue;
                }

                EmailCategory detectedCategory = EmailCategory.UNCATEGORIZED;

                // Evaluate against your processing rules
                for (EmailFilterRule rule : filteringRules) {
                    if (rule.matches(email)) {
                        detectedCategory = rule.getCategory();
                        break;
                    }
                }

                // Route your transient memory data to downstream logic based on classification
                if (detectedCategory == EmailCategory.RECRUITER_OUTREACH) {
                    // Pass metrics/signals downstream
                } else if (detectedCategory == EmailCategory.JOB_BOARD_LISTING) {
                    // Pass metrics/signals downstream
                }

                // 3. Compliance Guard: Permanently lock the file status using only un-reversible strings
                String cleanContentHash = EncryptionUtils.generateSHA256Hash(email.getBody());
                EmailLog logEntry = new EmailLog(email.getId(), cleanContentHash);

                emailRepository.save(logEntry);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}