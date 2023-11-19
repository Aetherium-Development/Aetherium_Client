package club.aetherium.api.account;

import lombok.Getter;
import lombok.Setter;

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
    public Account(final String username, String refreshToken) {
        this.username = username;
        this.refreshToken = refreshToken;
    }
}
