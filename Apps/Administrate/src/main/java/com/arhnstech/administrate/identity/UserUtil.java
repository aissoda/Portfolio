package com.arhnstech.administrate.identity;

import java.util.Locale;

public final class UserUtil {
    // make sure no instances are created for this class
    private UserUtil() {}


    public static String emailInputCheck (String emailInput){
        if(emailInput == null || emailInput.isEmpty()){
            throw new IllegalArgumentException("Please enter your email!");
        }

        String processedEmail = emailInput.strip().toLowerCase(Locale.ROOT);

        if(processedEmail.isBlank()){
            throw new IllegalArgumentException("Please enter your email!");
        }

        if(emailInput.length() > 254){
            throw new IllegalArgumentException("Please enter your email!");
        }

        return processedEmail;
    }

}
