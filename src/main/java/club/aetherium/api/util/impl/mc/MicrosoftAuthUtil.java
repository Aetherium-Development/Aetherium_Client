package club.aetherium.api.util.impl.mc;

import club.aetherium.client.mixin.IMinecraftMixin;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.web.WebHistory;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class MicrosoftAuthUtil extends JFrame {
    private StackPane mainPane = new StackPane();
    private String refreshToken, username; // refresh token/username stored here
    private CompletableFuture<MSAuthResult> future;
    private boolean completed;
    public MicrosoftAuthUtil() {
        this.setTitle("Login with Microsoft");
        this.setSize(600, 750);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        this.setContentPane(new JFXPanel());
    }

    private void startAuthentication(JFXPanel contentPane) {
        WebView webView = new WebView();
        webView.getEngine().setJavaScriptEnabled(true);
        webView.getEngine().load(Const.LOGIN_URL);
        webView.getEngine().getHistory().getEntries()
                .addListener((ListChangeListener<WebHistory.Entry>) browserHistory -> {
                    if (browserHistory.next() && browserHistory.wasAdded()) {
                        for (WebHistory.Entry entry : browserHistory.getAddedSubList()) {
                            if (entry.getUrl().startsWith(Const.REDIRECT_URL_SUFFIX)) {
                                Map<String, String> queryParameters = getQueryParameters(entry.getUrl());
                                String authenticationCode = queryParameters.get("code");
                                try {
                                    getAccessToken(authenticationCode);
                                } catch (ParseException | IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                });
        contentPane.setScene(new Scene(webView, getWidth(), getHeight()));
    }

    public static Map<String, String> getQueryParameters(String url) {
        try {
            URI uri = new URI(url);
            String query = uri.getQuery();
            String[] queryParams = query.split("&");
            Map<String, String> parameters = new HashMap<>();
            for (String param : queryParams) {
                String[] keyValue = param.split("=");
                if (keyValue.length == 2) {
                    parameters.put(keyValue[0], keyValue[1]);
                }
            }
            return parameters;
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }


    private void refreshT(String authenticationCode) throws ParseException, IOException {
        HttpPost post = new HttpPost(Const.AUTH_TOKEN_URL);
        post.addHeader("content-type", "application/x-www-form-urlencoded");

        List<NameValuePair> urlParameters = new ArrayList<NameValuePair>();
        urlParameters.add(new BasicNameValuePair("client_id", Const.CLIENT_ID));
        urlParameters.add(new BasicNameValuePair("refresh_token", authenticationCode));
        urlParameters.add(new BasicNameValuePair("grant_type", "refresh_token"));
        post.setEntity(new UrlEncodedFormEntity(urlParameters));

        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpResponse response = httpClient.execute(post);

        String accessToken = "";

        BufferedReader rd = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
        String responseLine = "";
        while ((responseLine = rd.readLine()) != null) {
            System.out.println(responseLine);
            JSONObject jsonObj = new JSONObject(responseLine);
            accessToken = jsonObj.getString("access_token");
            this.refreshToken = jsonObj.getString("refresh_token");
        }

        System.out.println("Endpoint: XBL");
        XBLToken(accessToken);
    }

    private void getAccessToken(String authenticationCode) throws ParseException, IOException {

        HttpPost post = new HttpPost(Const.AUTH_TOKEN_URL);
        post.addHeader("content-type", "application/x-www-form-urlencoded");

        List<NameValuePair> urlParameters = new ArrayList<NameValuePair>();
        urlParameters.add(new BasicNameValuePair("client_id", Const.CLIENT_ID));
        urlParameters.add(new BasicNameValuePair("code", authenticationCode));
        urlParameters.add(new BasicNameValuePair("grant_type", "authorization_code"));
        urlParameters.add(new BasicNameValuePair("redirect_uri", Const.REDIRECT_URL_SUFFIX));
        post.setEntity(new UrlEncodedFormEntity(urlParameters));

        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpResponse response = httpClient.execute(post);

        String accessToken = "";

        BufferedReader rd = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
        String responseLine = "";
        while ((responseLine = rd.readLine()) != null) {
            System.out.println(responseLine);
            JSONObject jsonObj = new JSONObject(responseLine);
            accessToken = jsonObj.getString("access_token");
            this.refreshToken = jsonObj.getString("refresh_token");
        }

        System.out.println("Endpoint: XBL");
        XBLToken(accessToken);
    }

    private void XBLToken(String accessToken) throws IOException {

        accessToken = "d=" + accessToken;
        Map<String, String> array = new LinkedHashMap<>();
        array.put("AuthMethod", "RPS");
        array.put("SiteName", "user.auth.xboxlive.com");
        array.put("RpsTicket", accessToken);

        Map<Object, Object> urlParameters = new LinkedHashMap<>();
        urlParameters.put("RelyingParty", "http://auth.xboxlive.com");
        urlParameters.put("TokenType", "JWT");
        urlParameters.put("Properties", array);

        URL url = new URL(Const.XBL_AUTH_URL);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");

        con.setRequestProperty("Content-Type", "application/json");
        con.setRequestProperty("x-xbl-contract-version", "1");
        con.setRequestProperty("Accept", "application/json");
        con.setDoOutput(true);

        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String json = gson.toJson(urlParameters);

        try (OutputStream os = con.getOutputStream()) {
            byte[] input = json.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
            StringBuilder response = new StringBuilder();
            JSONObject jsonObj = null;
            String responseLine = null;
            String XBLAccessToken = "";

            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());

                String XBLUserHash = "";

                jsonObj = new JSONObject(responseLine);
                XBLAccessToken = jsonObj.getString("Token");

                JSONObject displayClaims = jsonObj.getJSONObject("DisplayClaims");
                JSONArray xui = (JSONArray) displayClaims.get("xui");
                JSONObject XBLUserHashTemp = (JSONObject) xui.get(0);
                XBLUserHash = XBLUserHashTemp.get("uhs").toString();
            }
            System.out.println("Endpoint: XBL");

            XSTSToken(XBLAccessToken);
        }
    }

    private void XSTSToken(String XBLAccessToken) throws ClientProtocolException, IOException {

        String[] token = { XBLAccessToken };

        Map<Object, Object> array = new LinkedHashMap<>();
        array.put("UserTokens", token);
        array.put("SandboxId", "RETAIL");

        Map<Object, Object> urlParameters = new LinkedHashMap<>();
        urlParameters.put("RelyingParty", "rp://api.minecraftservices.com/");
        urlParameters.put("TokenType", "JWT");
        urlParameters.put("Properties", array);

        URL url = new URL(Const.XSTSAUTHURL);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");

        con.setRequestProperty("Content-Type", "application/json");
        con.setRequestProperty("x-xbl-contract-version", "1");
        con.setRequestProperty("Accept", "application/json");
        con.setDoOutput(true);

        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String json = gson.toJson(urlParameters);

        try (OutputStream os = con.getOutputStream()) {
            byte[] input = json.getBytes("utf-8");
            os.write(input, 0, input.length);
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
            StringBuilder response = new StringBuilder();
            String responseLine = null;
            String XSTSAccessToken = "";
            String XSTSUserHash = "";
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
                JSONObject jsonObj = new JSONObject(responseLine);
                XSTSAccessToken = jsonObj.getString("Token");

                JSONObject displayClaims = jsonObj.getJSONObject("DisplayClaims");
                JSONArray xui = (JSONArray) displayClaims.get("xui");
                JSONObject XSTSUserHashTemp = (JSONObject) xui.get(0);
                XSTSUserHash = XSTSUserHashTemp.get("uhs").toString();
            }
            System.out.println("Endpoint: MC");

            getMinecraftToken(XSTSUserHash, XSTSAccessToken);
        }

    }

    private void getMinecraftToken(String XSTSUserHash, String XSTSAccessToken) throws IOException {

        JSONObject json = new JSONObject();
        json.put("identityToken", "XBL3.0 x=" + XSTSUserHash.trim() + ";" + XSTSAccessToken.trim());
        json.put("ensureLegacyEnabled", true);

        CloseableHttpClient httpClient = HttpClientBuilder.create().build();

        try {
            HttpPost request = new HttpPost(Const.MC_LOGIN_URL);
            StringEntity params = new StringEntity(json.toString());
            request.addHeader("content-type", "application/json");
            request.setEntity(params);
            HttpResponse response = httpClient.execute(request);
            JSONObject result = new JSONObject(EntityUtils.toString(response.getEntity()));
            String mcToken = result.getString("access_token");
            System.out.println("Endpoint: MCS");

            checkMcStore(mcToken);

        } catch (Exception ex) {
            System.out.println(ex);
        } finally {
            httpClient.close();
        }

    }

    private void checkMcStore(String mcAccessToken)
            throws IOException, JSONException, ParseException, ClassNotFoundException, SQLException {

        boolean gameInStore = sendItemsGet(mcAccessToken);

        if (gameInStore) {
            checkMcProfile(mcAccessToken);
        }
    }

    private boolean sendItemsGet(String mcAccessToken) throws ClientProtocolException, IOException {

        CloseableHttpClient httpClient = HttpClients.createDefault();

        HttpGet request = new HttpGet(Const.MC_STORE_URL);
        request.addHeader("Authorization", "Bearer " + mcAccessToken);

        try (CloseableHttpResponse response = httpClient.execute(request)) {
            HttpEntity entity = response.getEntity();
            Header headers = entity.getContentType();

            JSONObject results = new JSONObject(EntityUtils.toString(response.getEntity()));
            JSONArray array = results.getJSONArray("items");

            if (!array.toList().isEmpty()) {
                httpClient.close();
                return true;
            }
            httpClient.close();
            return false;
        }
    }

    private void checkMcProfile(String mcAccessToken)
            throws JSONException, ParseException, IOException, ClassNotFoundException, SQLException {
        CloseableHttpClient httpClient = HttpClients.createDefault();

        HttpGet request = new HttpGet(Const.MC_PROFILE_URL);
        request.addHeader("Authorization", "Bearer " + mcAccessToken);

        try (CloseableHttpResponse response = httpClient.execute(request)) {

            HttpEntity entity = response.getEntity();
            Header headers = entity.getContentType();

            JSONObject results = new JSONObject(EntityUtils.toString(response.getEntity()));
            String displayname = (String) results.get("name");
            String uuid = (String) results.get("id");
            this.username = displayname;
            Session session = new Session(displayname, uuid, mcAccessToken, "mojang");
            MSAuthResult result = new MSAuthResult(refreshToken, username);
            ((IMinecraftMixin)Minecraft.getMinecraft()).setSession(session);
            this.future.complete(result);
            completed = true;
            mainPane.getScene().getWindow().hide();
        }
    }


    public CompletableFuture<MSAuthResult> start() {
        if (this.future != null) {
            return this.future;
        }

        this.future = new CompletableFuture<>();

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if(!completed)
                    future.complete(null);
            }
        });

        Platform.runLater(() -> this.init());
        return this.future;
    }

    public CompletableFuture<MSAuthResult> refresh(String code) {
        if (this.future != null) {
            return this.future;
        }

        this.future = new CompletableFuture<>();
        try {
            refreshT(code);
        } catch (ParseException | IOException e) {
            e.printStackTrace();
        }
        return this.future;
    }


    protected void init() {
        JFXPanel content = (JFXPanel) this.getContentPane();
        startAuthentication(content);
        this.setVisible(true);
    }
}