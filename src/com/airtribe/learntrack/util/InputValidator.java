package com.airtribe.learntrack.util;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    private InputValidator() {
    }

    public static int parseInt(String text) {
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
        boolean looksValid = atPosition > 0
                && cleaned.indexOf('.', atPosition) > atPosition + 1
                && !cleaned.endsWith(".")
                && !cleaned.contains(" ");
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
