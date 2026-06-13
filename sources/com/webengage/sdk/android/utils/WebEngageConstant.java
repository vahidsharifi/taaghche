package com.webengage.sdk.android.utils;

import android.util.Base64;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import defpackage.i0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class WebEngageConstant {
    public static final int a = 456647605;
    public static final List<b> b;
    public static final String[] c;
    public static final Map<String, Integer> d;

    public enum STYLE {
        BIG_PICTURE,
        BIG_TEXT,
        INBOX,
        CAROUSEL_V1,
        RATING_V1
    }

    public enum a {
        NOTIFICATION,
        SURVEY,
        PUSH
    }

    public static class b {
        public String a;
        public String b;
        public a c;

        public b() {
            this.a = "";
            this.b = "";
            this.c = null;
        }

        public b(String str, String str2, a aVar) {
            this.a = str;
            this.b = str2;
            this.c = aVar;
        }
    }

    public enum c {
        PAGE_RULE("pageRuleCode"),
        SESSION_RULE("sessionRuleCode"),
        EVENT_RULE("eventRuleCode");

        private String e;

        c(String str) {
            this.e = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.e;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        b = arrayList;
        arrayList.add(new b("notificationRuleList", "notificationEncId", a.NOTIFICATION));
        arrayList.add(new b("surveyRuleList", "surveyEncId", a.SURVEY));
        c = new String[]{Promotion.ACTION_VIEW, "click", "close", "view_session", "close_session"};
        HashMap map = new HashMap();
        d = map;
        map.put("push_notification_click", 2);
        map.put("push_notification_close", 2);
        map.put("push_notification_item_view", 2);
        map.put("push_notification_rating_submitted", 2);
        map.put("push_notification_rerender", 2);
        map.put("push_notification_received", 2);
        map.put("push_notification_view", 2);
        map.put("geofence_transition", 2);
        map.put("gcm_registered", 2);
        map.put("app_upgraded", 2);
        map.put("app_installed", 2);
    }

    public enum d {
        UPLOAD_EVENTS_URL("https://c.webengage.com/m2.jpg", "https://c.webengage.io/m2.jpg", "https://c.in.webengage.com/m2.jpg", "https://c.ir0.webengage.com/m2.jpg", "https://c.unl.webengage.com/m2.jpg"),
        EXCEPTION_END_POINT("https://c.webengage.com/e.jpg", "https://c.webengage.io/e.jpg", "https://c.in.webengage.com/e.jpg", "https://c.ir0.webengage.com/e.jpg", "https://c.unl.webengage.com/e.jpg"),
        USER_PROFILE_BASE("https://c.webengage.com/upf.js", "https://c.webengage.io/upf.js", "https://c.in.webengage.com/upf.js", "https://c.ir0.webengage.com/upf.js", "https://c.unl.webengage.com/upf.js"),
        JOURNEY_CONTEXT_BASE("https://c.webengage.com/jcx.js", "https://c.webengage.io/jcx.js", "https://c.in.webengage.com/jcx.js", "https://c.ir0.webengage.com/jcx.js", "https://c.unl.webengage.com/jcx.js"),
        RESOURCE_BASE("https://wsdk-files.webengage.com/", "https://s3.amazonaws.com/webengage-zfiles-gc/", "https://wsdk-files.in.webengage.com/", "https://wsdk-files.ir0.webengage.com/", "https://wsdk-files.webengage.com/"),
        PERSONALISATION_BASE("https://p.webengage.com", "https://p.webengage.io", "https://p.in.webengage.com", "https://p.ir0.webengage.com", "https://p.unl.webengage.com"),
        AMPLIFY_PUSH_BASE("https://c.webengage.com/push-amp", "https://c.webengage.io/push-amp", "https://c.in.webengage.com/push-amp", "https://c.ir0.webengage.com/push-amp", "https://c.unl.webengage.com/push-amp");

        private String[] i;

        d(String... strArr) {
            this.i = strArr;
        }

        public static String a(String str) {
            return RESOURCE_BASE.toString() + "webengage/" + str + "/android/v4.js";
        }

        public static String a(String str, String str2) {
            return str + "js/notification-layout-" + str2 + ".js";
        }

        public static String a(String str, String str2, String str3) {
            String str4;
            StringBuilder sb = new StringBuilder(AMPLIFY_PUSH_BASE.toString());
            i0.d(sb, "?sdkId=2", "&licenseCode=", str, "&luid=");
            sb.append(str2);
            if (!l.c(str3)) {
                try {
                    String strEncode = URLEncoder.encode(str3, "UTF-8");
                    sb.append("&cuid=");
                    sb.append(strEncode);
                } catch (UnsupportedEncodingException e) {
                    Logger.e("WebEngage", "Exception while url-encoding cuid: " + str3, e);
                }
            }
            try {
                String strA = l.a();
                String strEncode2 = URLEncoder.encode(String.format("%s:%s", strA.substring(0, 3), strA.substring(3)), "UTF-8");
                sb.append("&timezone=");
                sb.append(strEncode2);
            } catch (UnsupportedEncodingException e2) {
                e = e2;
                str4 = "Exception while url-encoding timezone in push-amplify url.";
                Logger.e("WebEngage", str4, e);
            } catch (Exception e3) {
                e = e3;
                str4 = "Exception while adding timezone in push-amplify url.";
                Logger.e("WebEngage", str4, e);
            }
            sb.append("&sdkVersion=");
            sb.append(32002.0d);
            return sb.toString();
        }

        public static String b(String str, String str2, String str3) {
            StringBuilder sb = new StringBuilder();
            sb.append(USER_PROFILE_BASE.toString());
            sb.append("?licenseCode=");
            sb.append(str3);
            sb.append("&luid=");
            sb.append(str);
            if (str2 != null && !str2.isEmpty()) {
                try {
                    String strEncode = URLEncoder.encode(str2, "UTF-8");
                    sb.append("&cuid=");
                    sb.append(strEncode);
                } catch (UnsupportedEncodingException unused) {
                }
            }
            return sb.toString();
        }

        public static String b(String str, String str2, String str3, String str4) {
            StringBuilder sb = new StringBuilder();
            sb.append(JOURNEY_CONTEXT_BASE.toString());
            sb.append("?licenseCode=");
            sb.append(str3);
            sb.append("&luid=");
            sb.append(str);
            if (str2 != null && !str2.isEmpty()) {
                try {
                    String strEncode = URLEncoder.encode(str2, "UTF-8");
                    sb.append("&cuid=");
                    sb.append(strEncode);
                } catch (UnsupportedEncodingException unused) {
                }
            }
            if (str4 != null) {
                try {
                    String strEncodeToString = Base64.encodeToString(str4.getBytes(), 0);
                    sb.append("&upfc2=");
                    sb.append(URLEncoder.encode(strEncodeToString, "UTF-8"));
                } catch (UnsupportedEncodingException unused2) {
                } catch (AssertionError unused3) {
                    Logger.e("WebEngage", " Error while encoding upfc to base 64");
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Enum
        public String toString() {
            String environment = WebEngage.get().getWebEngageConfig().getEnvironment();
            if ("aws".equals(environment)) {
                return this.i[0];
            }
            if ("gce".equals(environment)) {
                return this.i[1];
            }
            if ("in".equals(environment)) {
                return this.i[2];
            }
            if ("ir0".equals(environment)) {
                return this.i[3];
            }
            if ("unl".equals(environment)) {
                return this.i[4];
            }
            return null;
        }

        public static String a(String str, String str2, String str3, String str4) {
            StringBuilder sb = new StringBuilder();
            sb.append(PERSONALISATION_BASE.toString());
            sb.append("/users/");
            sb.append(str);
            sb.append("/");
            i0.c(sb, str2, "/templates/NOTIFICATION-", str3);
            if (str4 != null && !str4.isEmpty()) {
                try {
                    String strEncode = URLEncoder.encode(str4, "UTF-8");
                    sb.append("?cuid=");
                    sb.append(strEncode);
                } catch (UnsupportedEncodingException unused) {
                }
            }
            return sb.toString();
        }
    }
}
