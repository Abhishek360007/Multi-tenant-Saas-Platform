package com.abhishek.tenanthub.auth.jwt;

import com.abhishek.tenanthub.auth.service.JwtTokenService;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.AuthenticationManager;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class JwtAuthTokenFilterTest {

    @Test
    void apiRootIsPublicButOtherPathsRemainProtected() {
        var properties = mock(JwtTokenProperties.class);
        when(properties.getExcludePath()).thenReturn(new String[0]);
        var filter = new JwtAuthTokenFilter(
                properties,
                mock(JwtTokenService.class),
                mock(AuthenticationManager.class)
        );

        assertThat(filter.urlIgnore("/")).isTrue();
        assertThat(filter.urlIgnore("/private")).isFalse();
    }
}
