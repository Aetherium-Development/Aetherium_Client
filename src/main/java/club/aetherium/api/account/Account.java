package club.aetherium.api.account;

import lombok.Getter;
import lombok.Setter;

/**
 * The basic account (it's basically a java 17 record)
 *
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class Account {
    private String username;
    private String refreshToken;

    public Account() {}

    public Account(final String username, String refreshToken) {
        this.username = username;
        this.refreshToken = refreshToken;
    }
}