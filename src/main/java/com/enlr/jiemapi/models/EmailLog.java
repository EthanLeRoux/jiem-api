package com.enlr.jiemapi.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EmailLog extends ModelEntity<EmailLog> {
    private String gmailMessageId; // maps to the Google Gmail Message ID
    private String contentHash; // SHA-256 string

    public EmailLog() {}

    public EmailLog(String gmailMessageId, String contentHash) {
        this.gmailMessageId = gmailMessageId;
        this.contentHash = contentHash;
    }
}