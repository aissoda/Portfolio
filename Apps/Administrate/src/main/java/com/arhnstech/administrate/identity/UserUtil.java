package com.arhnstech.administrate.identity;

import java.util.Locale;
import java.util.regex.Pattern;

public final class UserUtil {
    // make sure no instances are created for this class
    private UserUtil() {}

    public static String normalizeEmail (String emailInput){
        if(emailInput == null || emailInput.isEmpty()){
            throw new IllegalArgumentException("Please enter a valid email!");
        }

        String processEmail = emailInput.strip().toLowerCase(Locale.ROOT);
        boolean hasWhitespace = processEmail.chars().anyMatch(Character::isWhitespace);

        if(hasWhitespace) {
            throw new IllegalArgumentException("Please enter a valid email!");
        }

        if(processEmail.length() > 254){
            throw new IllegalArgumentException("Please enter a valid email!");
        }

        return processEmail;
    }

}
