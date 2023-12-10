package club.aetherium.api.account;

import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * Represents a basic user account with a username and refresh token.
 *
 * <p>This class serves as a simple data container for user account information.</p>
 *
 * @author refactoring
 * @since 07-11-2023
 * @project Aetherium_Client
 */
@Getter
@Setter
public class Account {

    /**
     * The username associated with the account.
     */
    private String username;

    /**
     * The refresh token associated with the account.
     */
    private String refreshToken;

    /**
     * The last login time for the account.
     */
    private Date lastLogin;

    private SimpleAnimation animation = new SimpleAnimation(0);

    /**
     * Default constructor for the Account.
     */
    public Account() {
        // Default constructor
    }

    /**
     * Constructor with parameters for the Account.
     *
     * @param username      The username to set for the account.
     * @param refreshToken  The refresh token to set for the account.
     */
    public Account(final String username, String refreshToken, Date lastLogin) {
        this.username = username;
        this.refreshToken = refreshToken;
        this.lastLogin = lastLogin;
    }
}
