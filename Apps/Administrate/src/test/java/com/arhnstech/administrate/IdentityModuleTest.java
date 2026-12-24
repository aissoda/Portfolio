package com.arhnstech.administrate;

import com.arhnstech.administrate.identity.UserAccountService;
import com.arhnstech.administrate.identity.UserUtil;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
public class IdentityModuleTest {

    /* TEST FOR EMAIL INPUT*/
    @Test
    void processEmail(){
        assertThat(UserUtil.normalizeEmail(" abCd@gugel.CoM  ")).isEqualTo("abcd@gugel.com");
    }

    @Test
    void rejectMissingEmail(){
        assertThatThrownBy(() -> UserUtil.normalizeEmail(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectBlankEmail(){
        assertThatThrownBy(() -> UserUtil.normalizeEmail("     ")).isInstanceOf(IllegalArgumentException.class);
    }
}
