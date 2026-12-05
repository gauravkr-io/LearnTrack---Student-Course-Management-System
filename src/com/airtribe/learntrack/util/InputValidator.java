package com.airtribe.learntrack.util;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    private InputValidator() {
    }

    public static int parseInt(String text) {
        if (text == null) {
            throw new InvalidInputException("Please enter a number.");
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("'" + text + "' is not a valid number.");
        }
    }

    public static String requireText(String text, String fieldName) {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return text.trim();
    }

    public static String requireEmail(String email) {
        String cleaned = requireText(email, "Email");
        int atPosition = cleaned.indexOf('@');
        boolean hasSingleAt = atPosition > 0 && atPosition == cleaned.lastIndexOf('@');
        String domain = hasSingleAt ? cleaned.substring(atPosition + 1) : "";
        boolean looksValid = hasSingleAt
                && !cleaned.contains(" ")
                && domain.contains(".")
                && !domain.startsWith(".")
                && !domain.endsWith(".")
                && !domain.contains("..");
        if (!looksValid) {
            throw new InvalidInputException("'" + email + "' is not a valid email address.");
        }
        return cleaned;
    }

    public static int requireValidDuration(int weeks) {
        if (weeks < AppConstants.MIN_COURSE_WEEKS || weeks > AppConstants.MAX_COURSE_WEEKS) {
            throw new InvalidInputException("Duration must be between "
                    + AppConstants.MIN_COURSE_WEEKS + " and "
                    + AppConstants.MAX_COURSE_WEEKS + " weeks.");
        }
        return weeks;
    }
}
