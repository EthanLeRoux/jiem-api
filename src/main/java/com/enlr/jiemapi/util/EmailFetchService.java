package com.enlr.jiemapi.util;

import com.enlr.jiemapi.dto.EmailData;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePart;
import com.google.api.services.gmail.model.MessagePartHeader;
import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmailFetchService {

    @Autowired
    private GmailService gmailService;

    /**
     * Fetches emails that match a specific Gmail query string.
     * Evaluates pages of 500 records at a time until all matches are retrieved.
     * * @param query The standard Gmail search string (e.g., "subject:hiring OR 'job alert'")
     * @return A list of populated EmailData objects matching the criteria
     * Example Use:
     * String jobQuery = "(subject:(\"job listing\" OR \"hiring\" OR \"vacancy\") OR \"job alert\")";
     * List<EmailData> results = fetchService.fetchEmailsWithQuery(jobQuery);
     */
    public List<EmailData> fetchEmailsWithQuery(String query) throws Exception {
        Gmail service = gmailService.getGmailService();
        List<EmailData> matchedEmails = new ArrayList<>();
        String nextPageToken = null;

        do {
            // 1. Prepare the list request with a max page size limit (max allowed is 500)
            Gmail.Users.Messages.List request = service.users().messages().list("me")
                    .setMaxResults(500L);

            // 2. Inject your flexible search query parameters
            if (query != null && !query.trim().isEmpty()) {
                request.setQ(query);
            }

            // 3. Keep tracking the cursor pagination position across loop cycles
            if (nextPageToken != null) {
                request.setPageToken(nextPageToken);
            }

            ListMessagesResponse response = request.execute();
            List<Message> messages = response.getMessages();

            // 4. Download and map the full email structural payloads if matching IDs exist
            if (messages != null) {
                for (Message msgSummary : messages) {
                    try {
                        Message fullMessage = service.users().messages().get("me", msgSummary.getId())
                                .setFormat("full")
                                .execute();

                        matchedEmails.add(mapToEmailData(fullMessage));
                    } catch (IOException e) {
                        // Log individual read failures so one corrupt email doesn't crash the entire loop
                        System.err.println("Skipping email ID: " + msgSummary.getId() + " due to read error: " + e.getMessage());
                    }
                }
            }

            // Pick up the next token sequence pointer
            nextPageToken = response.getNextPageToken();

        } while (nextPageToken != null);

        return matchedEmails;
    }

    private EmailData mapToEmailData(Message message) {
        Map<String, String> headersMap = new HashMap<>();
        if (message.getPayload().getHeaders() != null) {
            for (MessagePartHeader header : message.getPayload().getHeaders()) {
                headersMap.put(header.getName().toLowerCase(), header.getValue());
            }
        }

        String body = extractBody(message.getPayload());
        return new EmailData(message.getId(), message.getSnippet(), headersMap, body);
    }

    private String extractBody(MessagePart part) {
        if (part == null) return "";
        if (part.getBody() != null && part.getBody().getData() != null) {
            return new String(Base64.decodeBase64(part.getBody().getData()));
        }
        if (part.getParts() != null) {
            for (MessagePart subPart : part.getParts()) {
                if ("text/plain".equalsIgnoreCase(subPart.getMimeType())) {
                    return extractBody(subPart);
                }
            }
            return extractBody(part.getParts().get(0));
        }
        return "";
    }
}