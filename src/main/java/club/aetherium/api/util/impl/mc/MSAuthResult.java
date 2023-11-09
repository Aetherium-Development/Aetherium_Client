package club.aetherium.api.util.impl.mc;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
@Getter
@AllArgsConstructor
public class MSAuthResult {
    private final String refreshToken, username;
}