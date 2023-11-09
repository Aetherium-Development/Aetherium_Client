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
 * Manages accounts stored in accounts.json.
 *
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class AccountManager {
    private ArrayList<Account> accounts;
    private final Gson gson;
    private File accountsFile;
    private Account previous;

    public AccountManager() {
        this.accounts = new ArrayList<Account>();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.accountsFile = new File(new File(new File(System.getProperty("user.home"), ".aetherium"), "settings"), "accounts.json");
        this.load();
    }

    /**
     * Add an account to the accounts list.
     * @param account The account to add.
     */
    public void createAccount(Account account) {
        setPrevious(account);
        this.getAccounts().add(account);
    }


    /**
     * Save the accounts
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
        }
        catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Load the accounts
     */
    public void load() {
        if (!this.accountsFile.exists()) {
            this.save();
            return;
        }


        try {
            JsonObject json = new JsonParser().parse(new FileReader(this.accountsFile)).getAsJsonObject();
            this.fromJson(json);

            if(previous != null) {
                if (previous.getRefreshToken().equals("CRACKED")) {
                    SessionChanger.getInstance().setUserOffline(previous.getUsername());
                } else {
                    SessionChanger.getInstance().setUserMicrosoft(previous.getRefreshToken(), previous.getUsername());
                }
            }
        }
        catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Convert the accounts into a {@link com.google.gson.JsonObject}
     * @return The accounts as a {@link com.google.gson.JsonObject}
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
     * Load the accounts from the {@link com.google.gson.JsonObject}.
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
     * Remove an account
     * @param username The username of the account
     */
    public void remove(String username) {
        this.getAccounts().removeIf(account -> account.getUsername().equalsIgnoreCase(username));
    }

    /**
     * Check if an account exists
     * @param username
     */
    public boolean exists(String username) {
        AtomicBoolean bl = new AtomicBoolean(false);
        this.getAccounts().forEach(account -> {
            bl.set(account.getUsername().equalsIgnoreCase(username));
        });
        return bl.get();
    }

    /**
     * Get an account by its name
     * @param name The name of the account
     * @return The account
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