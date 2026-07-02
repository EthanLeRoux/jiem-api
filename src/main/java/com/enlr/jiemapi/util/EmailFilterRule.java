package com.enlr.jiemapi.util;

import com.enlr.jiemapi.dto.EmailData;
import com.enlr.jiemapi.util.EmailCategory;

public interface EmailFilterRule {
    boolean matches(EmailData email);
    EmailCategory getCategory();
}