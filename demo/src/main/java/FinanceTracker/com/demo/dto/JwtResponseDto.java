package FinanceTracker.com.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.Authentication;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponseDto {

    private String accessToken;
    private String tokenType = "Bearer";
    private Long id;
    private String username;
    private String email;

    public String generateToken(Authentication authentication) {
        return generateToken(authentication);
    }
}