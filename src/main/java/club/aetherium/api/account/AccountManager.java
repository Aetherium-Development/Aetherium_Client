package club.aetherium.api.account;

import club.aetherium.api.util.impl.general.AccountUtil;
import club.aetherium.api.util.impl.general.SessionChanger;
import club.aetherium.api.util.impl.io.Logger;
import com.google.gson.*;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Manages user accounts stored in accounts.json.
 *
 * <p>This class provides methods to manage user accounts, including adding, removing, saving, and loading accounts.
 * It also handles interactions with the accounts.json file.</p>
 *
 * @author refactoring
 * @since 07-11-2023
 * @project Aetherium_Client
 */
@Getter
@Setter
public class AccountManager {
    private ArrayList<Account> accounts;
    private final Gson gson;
    private File accountsFile;
    private Account previous;

    /**
     * Default constructor for AccountManager.
     * Loads the accounts from the file.
     */
    public AccountManager() {
        this.accounts = new ArrayList<>();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.accountsFile = new File(new File(new File(new File(new File(System.getProperty("user.home"), "AppData"), "Roaming"), ".aetherium"), "settings"), "accounts.json");
        this.load();
    }

    /**
     * Adds an account to the accounts list.
     *
     * @param account The account to add.
     */
    public void createAccount(Account account) {
        setPrevious(account);
        this.getAccounts().add(account);
    }

    /**
     * Saves the accounts to the accounts.json file.
     */
    public void save() {
        if (this.accountsFile == null) {
            return;
        }

        try {
            if (!this.accountsFile.exists()) {
                this.accountsFile.createNewFile();
                Logger.info("Created a new file.");
            }
            PrintWriter printWriter = new PrintWriter(this.accountsFile);
            printWriter.write(this.gson.toJson(this.toJson()));
            printWriter.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Loads the accounts from the accounts.json file.
     */
    public void load() {
        if (!this.accountsFile.exists()) {
            this.save();
            return;
        }

        try {
            JsonObject json = new JsonParser().parse(new FileReader(this.accountsFile)).getAsJsonObject();
            this.fromJson(json);

            if (previous != null) {
                if (previous.getRefreshToken().equals("CRACKED")) {
                    SessionChanger.getInstance().setUserOffline(previous.getUsername());
                } else {
                    SessionChanger.getInstance().setUserMicrosoft(previous.getRefreshToken(), previous.getUsername());
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Converts the accounts into a {@link com.google.gson.JsonObject}.
     *
     * @return The accounts as a {@link com.google.gson.JsonObject}.
     */
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        this.getAccounts().forEach(account -> jsonArray.add(AccountUtil.toJson(account)));
        if (this.previous != null) {
            jsonObject.add("selected", AccountUtil.toJson(previous));
        }
        jsonObject.add("accounts", jsonArray);
        return jsonObject;
    }

    /**
     * Loads the accounts from the {@link com.google.gson.JsonObject}.
     *
     * @param json The {@link com.google.gson.JsonObject} containing the accounts.
     */
    public void fromJson(JsonObject json) {
        if (json.has("selected")) {
            Account account = AccountUtil.fromJson(json.get("selected").getAsJsonObject());
            this.previous = account;
        }
        JsonArray jsonArray = json.get("accounts").getAsJsonArray();
        jsonArray.forEach(jsonElement -> {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Account account = AccountUtil.fromJson(jsonObject);
            if (this.getAccountByName(account.getUsername()) == null) {
                this.getAccounts().add(account);
            }
        });
    }

    /**
     * Removes an account by its username.
     *
     * @param username The username of the account to remove.
     */
    public void remove(String username) {
        this.getAccounts().removeIf(account -> account.getUsername().equalsIgnoreCase(username));
    }

    /**
     * Checks if an account with the given username exists.
     *
     * @param username The username to check.
     * @return True if the account exists, false otherwise.
     */
    public boolean exists(String username) {
        AtomicBoolean bl = new AtomicBoolean(false);
        this.getAccounts().forEach(account -> {
            bl.set(account.getUsername().equalsIgnoreCase(username));
        });
        return bl.get();
    }

    /**
     * Retrieves an account by its username.
     *
     * @param name The username of the account to retrieve.
     * @return The account with the specified username, or null if not found.
     */
    public Account getAccountByName(String name) {
        for (Account account : this.getAccounts()) {
            if (account.getUsername().equalsIgnoreCase(name)) {
                return account;
            }
        }
        return null;
    }
}
