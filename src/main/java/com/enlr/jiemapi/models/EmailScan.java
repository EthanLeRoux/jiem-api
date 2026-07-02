package com.enlr.jiemapi.models;

import java.time.LocalDateTime;

public class EmailScan {
    String id;
    String userId;
    String sourceEmailId;       // provider message ID (Gmail/Outlook)
    LocalDateTime scannedAt;
    String status; // 'pending' | 'processed' | 'failed';
    String rawSubject;
    String rawSender;
    String jobDataId;
}
