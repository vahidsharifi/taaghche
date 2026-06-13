package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.utils.Gender;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
class l0 implements User {
    public Context a;
    public Analytics b;

    public l0(Context context, Analytics analytics) {
        this.a = null;
        this.b = null;
        this.a = context.getApplicationContext();
        this.b = analytics;
    }

    private boolean a(Object obj, String str) {
        if (obj != null) {
            return true;
        }
        Logger.e("WebEngage", "Found user attribute value as null");
        Logger.e("WebEngage", "Rejecting user attribute : " + str);
        return false;
    }

    private boolean a(String str) {
        StringBuilder sb;
        String str2;
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Attribute name is Invalid");
            sb = new StringBuilder();
            str2 = "Rejecting  user attribute : ";
        } else {
            if (!str.startsWith("we_")) {
                return true;
            }
            Logger.e("WebEngage", "Found prefix \"we_\" on custom attribute name : " + str);
            sb = new StringBuilder();
            str2 = "Rejecting user attribute : ";
        }
        sb.append(str2);
        sb.append(str);
        Logger.e("WebEngage", sb.toString());
        return false;
    }

    public void a() {
        String string = new UUID(System.currentTimeMillis(), UUID.randomUUID().getLeastSignificantBits()).toString();
        Logger.d("WebEngage", "New luid: " + string);
        this.b.a().k(string);
        i.a(this.a).onAnonymousIdChanged(this.a, string);
    }

    @Override // com.webengage.sdk.android.User
    public void deleteAttribute(String str) {
        if (a(str)) {
            HashMap map = new HashMap();
            map.put(str, null);
            this.b.a(k.b("user_delete_attributes", null, map, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void deleteAttributes(List<String> list) {
        if (list == null) {
            Logger.e("WebEngage", "Attribute list is Invalid");
            return;
        }
        HashMap map = new HashMap();
        for (String str : list) {
            if (a(str)) {
                map.put(str, null);
            }
        }
        this.b.a(k.b("user_delete_attributes", null, map, null, this.a));
    }

    @Override // com.webengage.sdk.android.User
    public void loggedIn(String str) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "ILLEGAL ARGUMENT : User Identifier");
            return;
        }
        HashMap map = new HashMap();
        map.put("cuid", com.webengage.sdk.android.utils.l.a(str, 100));
        this.b.a(k.b("user_logged_in", null, null, map, this.a));
    }

    @Override // com.webengage.sdk.android.User
    public void loggedOut() {
        this.b.a(k.b("user_logged_out", null, null, null, this.a));
    }

    @Override // com.webengage.sdk.android.User
    public void login(String str) {
        loggedIn(str);
    }

    @Override // com.webengage.sdk.android.User
    public void logout() {
        loggedOut();
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, Boolean bool) {
        if (a(str) && a(bool, str)) {
            HashMap map = new HashMap();
            map.put(str, bool);
            this.b.a(k.b("user_update", null, map, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, Number number) {
        if (a(str) && a(number, str)) {
            HashMap map = new HashMap();
            map.put(str, number);
            this.b.a(k.b("user_update", null, map, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, String str2) {
        if (a(str) && a(str2, str)) {
            HashMap map = new HashMap();
            map.put(str, str2);
            this.b.a(k.b("user_update", null, map, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, Date date) {
        if (a(str) && a(date, str)) {
            HashMap map = new HashMap();
            map.put(str, date);
            this.b.a(k.b("user_update", null, map, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, List<? extends Object> list) {
        if (a(str) && a(list, str)) {
            HashMap map = new HashMap();
            map.put(str, list);
            this.b.a(k.b("user_update", null, map, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setAttributes(Map<String, ? extends Object> map) {
        if (map == null || map.size() == 0) {
            Logger.e("WebEngage", "ILLEGAL ARGUMENT : attributes");
            return;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (a(key) && a(value, key)) {
                map2.put(key, value);
            }
        }
        this.b.a(k.b("user_update", null, map2, null, this.a));
    }

    @Override // com.webengage.sdk.android.User
    public void setBirthDate(Integer num, Integer num2, Integer num3) {
        n0 n0Var = n0.e;
        if (a(num, n0Var.toString()) && a(num2, n0Var.toString()) && a(num3, n0Var.toString())) {
            try {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                gregorianCalendar.clear();
                gregorianCalendar.set(num.intValue(), num2.intValue() - 1, num3.intValue());
                Date time = gregorianCalendar.getTime();
                HashMap map = new HashMap();
                map.put(n0Var.toString(), time);
                this.b.a(k.b("user_update", map, null, null, this.a));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setBirthDate(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            Date date = simpleDateFormat.parse(str);
            HashMap map = new HashMap();
            map.put(n0.e.toString(), date);
            this.b.a(k.b("user_update", map, null, null, this.a));
        } catch (ParseException unused) {
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setCompany(String str) {
        n0 n0Var = n0.i;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setEmail(String str) {
        n0 n0Var = n0.c;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setFirstName(String str) {
        n0 n0Var = n0.a;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setGender(Gender gender) {
        n0 n0Var = n0.f;
        if (a(gender, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), gender.toString());
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setHashedEmail(String str) {
        n0 n0Var = n0.d;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setHashedPhoneNumber(String str) {
        n0 n0Var = n0.h;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setLastName(String str) {
        n0 n0Var = n0.b;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setLocation(double d, double d2) {
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(d));
        map.put("longitude", Double.valueOf(d2));
        this.b.a(k.b("user_update_geo_info", map, null, null, this.a));
    }

    @Override // com.webengage.sdk.android.User
    public void setOptIn(Channel channel, boolean z) {
        if (a(channel, "Channel")) {
            HashMap map = new HashMap();
            map.put(channel.toString(), Boolean.valueOf(z));
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setPhoneNumber(String str) {
        n0 n0Var = n0.g;
        if (a(str, n0Var.toString())) {
            HashMap map = new HashMap();
            map.put(n0Var.toString(), str);
            this.b.a(k.b("user_update", map, null, null, this.a));
        }
    }

    @Override // com.webengage.sdk.android.User
    public void setUserProfile(UserProfile userProfile) {
        if (userProfile == null) {
            return;
        }
        if (userProfile.b() != null && userProfile.b().size() > 0) {
            this.b.a(k.b("user_update", userProfile.b(), null, null, this.a));
        }
        if (userProfile.a() == null || userProfile.a().size() <= 1) {
            return;
        }
        setLocation(((Double) userProfile.a().get("latitude")).doubleValue(), ((Double) userProfile.a().get("longitude")).doubleValue());
    }
}
