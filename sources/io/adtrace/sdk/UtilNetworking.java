package io.adtrace.sdk;

import android.net.Uri;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import defpackage.h0;
import defpackage.i0;
import defpackage.p12;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UtilNetworking {
    private static String userAgent;

    public interface IConnectionOptions {
        void applyConnectionOptions(HttpsURLConnection httpsURLConnection, String str);
    }

    public static class a implements IConnectionOptions {
        @Override // io.adtrace.sdk.UtilNetworking.IConnectionOptions
        public final void applyConnectionOptions(HttpsURLConnection httpsURLConnection, String str) {
            httpsURLConnection.setRequestProperty("Client-SDK", str);
            httpsURLConnection.setConnectTimeout(60000);
            httpsURLConnection.setReadTimeout(60000);
            if (UtilNetworking.userAgent != null) {
                httpsURLConnection.setRequestProperty(AbstractSpiCall.HEADER_USER_AGENT, UtilNetworking.userAgent);
            }
        }
    }

    private static String buildAuthorizationHeader(Map<String, String> map, String str, String str2, String str3) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Map<String, String> signature = getSignature(map, str3, str);
        String string = Util.formatString("Signature %s,%s,%s,%s", Util.formatString("secret_id=\"%s\"", str2), Util.formatString("signature=\"%s\"", Util.sha256(signature.get("clear_signature"))), Util.formatString("algorithm=\"%s\"", "sha256"), Util.formatString("headers=\"%s\"", signature.get("fields")));
        getLogger().verbose("authorizationHeader: %s", string);
        return string;
    }

    private static Uri buildUri(String str, Map<String, String> map, String str2) {
        String path;
        Uri.Builder builder = new Uri.Builder();
        String protocol = "https";
        String authority = Constants.AUTHORITY;
        try {
            String baseUrl = AdTraceFactory.getBaseUrl();
            if (str2 != null) {
                baseUrl = baseUrl + str2;
            }
            URL url = new URL(baseUrl);
            protocol = url.getProtocol();
            authority = url.getAuthority();
            path = url.getPath();
        } catch (MalformedURLException e) {
            getLogger().error("Unable to parse endpoint (%s)", e.getMessage());
            path = "";
        }
        builder.scheme(protocol);
        builder.encodedAuthority(authority);
        builder.path(path);
        builder.appendPath(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        builder.appendQueryParameter("sent_at", Util.dateFormatter.format(Long.valueOf(System.currentTimeMillis())));
        return builder.build();
    }

    public static ResponseData createGETHttpsURLConnection(ActivityPackage activityPackage, String str) throws Exception {
        try {
            HashMap map = new HashMap(activityPackage.getParameters());
            String strExtractAppSecret = extractAppSecret(map);
            String strExtractSecretId = extractSecretId(map);
            extractEventCallbackId(map);
            HttpsURLConnection httpsURLConnection = AdTraceFactory.getHttpsURLConnection(new URL(buildUri(activityPackage.getPath(), map, str).toString()));
            AdTraceFactory.getConnectionOptions().applyConnectionOptions(httpsURLConnection, activityPackage.getClientSdk());
            String strBuildAuthorizationHeader = buildAuthorizationHeader(map, strExtractAppSecret, strExtractSecretId, activityPackage.getActivityKind().toString());
            if (strBuildAuthorizationHeader != null) {
                httpsURLConnection.setRequestProperty("Authorization", strBuildAuthorizationHeader);
            }
            httpsURLConnection.setRequestMethod("GET");
            return readHttpResponse(httpsURLConnection, activityPackage);
        } catch (Exception e) {
            throw e;
        }
    }

    public static ResponseData createPOSTHttpsURLConnection(String str, ActivityPackage activityPackage, int i) throws Exception {
        HttpsURLConnection httpsURLConnection;
        HashMap map;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = null;
        try {
            try {
                httpsURLConnection = AdTraceFactory.getHttpsURLConnection(new URL(str));
                map = new HashMap(activityPackage.getParameters());
                AdTraceFactory.getConnectionOptions().applyConnectionOptions(httpsURLConnection, activityPackage.getClientSdk());
                String strExtractAppSecret = extractAppSecret(map);
                String strExtractSecretId = extractSecretId(map);
                extractEventCallbackId(map);
                String strBuildAuthorizationHeader = buildAuthorizationHeader(map, strExtractAppSecret, strExtractSecretId, activityPackage.getActivityKind().toString());
                if (strBuildAuthorizationHeader != null) {
                    httpsURLConnection.setRequestProperty("Authorization", strBuildAuthorizationHeader);
                }
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            dataOutputStream.writeBytes(getPostDataString(map, i));
            ResponseData httpResponse = readHttpResponse(httpsURLConnection, activityPackage);
            try {
                dataOutputStream.flush();
                dataOutputStream.close();
            } catch (Exception unused) {
            }
            return httpResponse;
        } catch (Exception e2) {
            throw e2;
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            if (dataOutputStream2 != null) {
                try {
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    private static String extractAppSecret(Map<String, String> map) {
        return map.remove("app_secret");
    }

    private static void extractEventCallbackId(Map<String, String> map) {
        map.remove("event_callback_id");
    }

    private static String extractSecretId(Map<String, String> map) {
        return map.remove("secret_id");
    }

    private static ILogger getLogger() {
        return AdTraceFactory.getLogger();
    }

    private static String getPostDataString(Map<String, String> map, int i) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            String strEncode = URLEncoder.encode(next.getKey(), "UTF-8");
            String value = next.getValue();
            String strEncode2 = value != null ? URLEncoder.encode(value, "UTF-8") : "";
            if (sb.length() > 0) {
                sb.append("&");
            }
            i0.c(sb, strEncode, "=", strEncode2);
        }
        String str = Util.dateFormatter.format(Long.valueOf(System.currentTimeMillis()));
        sb.append("&");
        sb.append(URLEncoder.encode("sent_at", "UTF-8"));
        sb.append("=");
        sb.append(URLEncoder.encode(str, "UTF-8"));
        if (i > 0) {
            sb.append("&");
            sb.append(URLEncoder.encode("queue_size", "UTF-8"));
            sb.append("=");
            sb.append(URLEncoder.encode("" + i, "UTF-8"));
        }
        return sb.toString();
    }

    private static Map<String, String> getSignature(Map<String, String> map, String str, String str2) {
        String str3 = map.get("created_at");
        String validIdentifier = getValidIdentifier(map);
        String str4 = map.get(validIdentifier);
        HashMap map2 = new HashMap();
        map2.put("app_secret", str2);
        map2.put("created_at", str3);
        map2.put("activity_kind", str);
        map2.put(validIdentifier, str4);
        String strA = "";
        String string = "";
        for (Map.Entry entry : map2.entrySet()) {
            if (entry.getValue() != null) {
                strA = h0.a(p12.a(strA), (String) entry.getKey(), " ");
                StringBuilder sbA = p12.a(string);
                sbA.append((String) entry.getValue());
                string = sbA.toString();
            }
        }
        String strSubstring = strA.substring(0, strA.length() - 1);
        HashMap map3 = new HashMap();
        map3.put("clear_signature", string);
        map3.put("fields", strSubstring);
        return map3;
    }

    private static String getValidIdentifier(Map<String, String> map) {
        if (map.get("gps_adid") != null) {
            return "gps_adid";
        }
        if (map.get("fire_adid") != null) {
            return "fire_adid";
        }
        if (map.get("android_id") != null) {
            return "android_id";
        }
        if (map.get("mac_sha1") != null) {
            return "mac_sha1";
        }
        if (map.get("mac_md5") != null) {
            return "mac_md5";
        }
        if (map.get("android_uuid") != null) {
            return "android_uuid";
        }
        return null;
    }

    private static ResponseData readHttpResponse(HttpsURLConnection httpsURLConnection, ActivityPackage activityPackage) {
        JSONObject jSONObject;
        StringBuffer stringBuffer = new StringBuffer();
        ILogger logger = getLogger();
        ResponseData responseDataBuildResponseData = ResponseData.buildResponseData(activityPackage);
        try {
            try {
                httpsURLConnection.connect();
                Integer numValueOf = Integer.valueOf(httpsURLConnection.getResponseCode());
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(numValueOf.intValue() >= 400 ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                }
                httpsURLConnection.disconnect();
                String string = stringBuffer.toString();
                logger.verbose("Response: %s", string);
                if (numValueOf.intValue() == 429) {
                    logger.error("Too frequent requests to the endpoint (429)", new Object[0]);
                    return responseDataBuildResponseData;
                }
                if (string != null && string.length() != 0) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException e) {
                        String string2 = Util.formatString("Failed to parse json response. (%s)", e.getMessage());
                        logger.error(string2, new Object[0]);
                        responseDataBuildResponseData.message = string2;
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        return responseDataBuildResponseData;
                    }
                    responseDataBuildResponseData.jsonResponse = jSONObject;
                    String strOptString = jSONObject.optString("message", null);
                    responseDataBuildResponseData.message = strOptString;
                    responseDataBuildResponseData.timestamp = jSONObject.optString(CrashlyticsController.FIREBASE_TIMESTAMP, null);
                    responseDataBuildResponseData.adid = jSONObject.optString("adid", null);
                    String strOptString2 = jSONObject.optString("tracking_state", null);
                    if (strOptString2 != null && strOptString2.equals("opted_out")) {
                        responseDataBuildResponseData.trackingState = TrackingState.OPTED_OUT;
                    }
                    if (strOptString == null) {
                        strOptString = "No message found";
                    }
                    if (numValueOf.intValue() == 200) {
                        logger.info("%s", strOptString);
                        responseDataBuildResponseData.success = true;
                    } else {
                        logger.error("%s", strOptString);
                    }
                }
                return responseDataBuildResponseData;
            } catch (Exception e2) {
                logger.error("Failed to read response. (%s)", e2.getMessage());
                throw e2;
            }
        } catch (Throwable th) {
            if (httpsURLConnection != null) {
                httpsURLConnection.disconnect();
            }
            throw th;
        }
    }

    public static void setUserAgent(String str) {
        userAgent = str;
    }
}
