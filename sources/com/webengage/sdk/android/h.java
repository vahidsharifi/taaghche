package com.webengage.sdk.android;

import android.content.Context;
import android.content.SharedPreferences;
import com.webengage.sdk.android.utils.DataType;
import defpackage.ze;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static final List<String> a;
    public Context b;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add("com.webengage.static.interfaceID");
    }

    public h(Context context) {
        this.b = null;
        this.b = context.getApplicationContext();
    }

    private Set<String> m() {
        return new HashSet(b("webengage_prefs.txt").getStringSet("push_shown", new HashSet()));
    }

    public void a() {
        Set<String> setM = m();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        HashSet hashSet = new HashSet();
        for (String str : setM) {
            try {
                if (System.currentTimeMillis() - simpleDateFormat.parse(str.substring(str.lastIndexOf(" ") + 1)).getTime() < 604800000) {
                    hashSet.add(str);
                }
            } catch (ParseException e) {
                Logger.e("WebEngage", "Exception while parsing push shown date", e);
            }
        }
        a("push_shown", hashSet);
    }

    public void a(long j) {
        a("amplify_interval", Long.valueOf(j));
    }

    public void a(String str, String str2) {
        a("webengage_volatile_prefs.txt", str, str2, true);
    }

    public void a(List<String> list) {
        try {
            a("com.webengage.session.evaluatedIds", DataType.convert(list, DataType.STRING, false));
        } catch (Exception unused) {
        }
    }

    public void a(Map<String, Map<String, String>> map) {
        try {
            a("com.webengage.session.variations", DataType.convert(map, DataType.STRING, false));
        } catch (Exception unused) {
        }
    }

    public boolean a(String str) {
        return b(str).edit().clear().commit();
    }

    public boolean a(String str, Object obj) {
        return a(str, obj, true);
    }

    public boolean a(String str, Object obj, boolean z) {
        return a(a.contains(str) ? "webengage_persistent_prefs.txt" : "webengage_prefs.txt", str, obj, z);
    }

    public boolean a(String str, String str2, Object obj, boolean z) {
        SharedPreferences sharedPreferencesB = b(str);
        if (sharedPreferencesB == null) {
            return false;
        }
        if (!z && sharedPreferencesB.contains(str2)) {
            return true;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        if (obj instanceof String) {
            editorEdit.putString(str2, String.valueOf(obj));
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str2, ((Integer) obj).intValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str2, ((Float) obj).floatValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str2, ((Long) obj).longValue());
        } else if (obj instanceof Set) {
            editorEdit.putStringSet(str2, (Set) obj);
        }
        editorEdit.apply();
        return true;
    }

    public long b() {
        return b("webengage_prefs.txt").getLong("amplify_interval", 10800000L);
    }

    public SharedPreferences b(String str) {
        return this.b.getSharedPreferences(str, 0);
    }

    public void b(long j) {
        a("session_destroy_time", Long.valueOf(j));
    }

    public String c(String str) {
        return b("webengage_volatile_prefs.txt").getString(str, "");
    }

    public boolean c() {
        return b("webengage_volatile_prefs.txt").getBoolean("com.webengage.static.app_crashed", false);
    }

    public String d() {
        return b("webengage_prefs.txt").getString("com.webengage.static.cuid", "");
    }

    public void d(String str) {
        SharedPreferences.Editor editorEdit = b("webengage_volatile_prefs.txt").edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public String e() {
        return b("webengage_prefs.txt").getString("com.webengage.static.hwRegID", "");
    }

    public void e(String str) {
        Logger.d("WebEngage", "HW token: " + str);
        a("com.webengage.static.hwRegID", (Object) str);
    }

    public String f() {
        String string = b("webengage_persistent_prefs.txt").getString("com.webengage.static.interfaceID", "");
        if (string.isEmpty()) {
            string = b("webengage_prefs.txt").getString("com.webengage.static.interfaceID", "");
        }
        Logger.d("WebEngage", "Fetching INTERFACE_ID_KEY: " + string);
        return string;
    }

    public void f(String str) {
        Logger.d("WebEngage", "Push token: " + str);
        a("com.webengage.static.regID", (Object) str);
    }

    public String g() {
        return b("webengage_prefs.txt").getString("com.webengage.static.luid", "");
    }

    public void g(String str) {
        if (str != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            String strD = ze.d(str, " ", simpleDateFormat.format(new Date()));
            Set<String> setM = m();
            setM.add(strD);
            a("push_shown", setM);
        }
    }

    public String h() {
        return b("webengage_prefs.txt").getString("com.webengage.static.regID", "");
    }

    public void h(String str) {
        Logger.d("WebEngage", "MI token: " + str);
        a("com.webengage.static.mIregID", (Object) str);
    }

    public String i() {
        return b("webengage_prefs.txt").getString("com.webengage.session.suid", "");
    }

    public long j() {
        return b("webengage_prefs.txt").getLong("session_destroy_time", -1L);
    }

    public List<String> k() {
        try {
            return (List) DataType.convert(b("webengage_prefs.txt").getString("com.webengage.session.evaluatedIds", ""), DataType.LIST, false);
        } catch (Exception unused) {
            return null;
        }
    }

    public Set<String> l() {
        Set<String> setM = m();
        HashSet hashSet = new HashSet();
        for (String str : setM) {
            hashSet.add(str.substring(0, str.lastIndexOf(" ")));
        }
        return hashSet;
    }

    public Map<String, Map<String, String>> n() {
        try {
            return (Map) DataType.convert(b("webengage_prefs.txt").getString("com.webengage.session.variations", ""), DataType.MAP, false);
        } catch (Exception unused) {
            return null;
        }
    }

    public int o() {
        return b("webengage_prefs.txt").getInt("com.webengage.static.version_code", -1);
    }

    public String p() {
        return b("webengage_prefs.txt").getString("com.webengage.static.mIregID", "");
    }

    public boolean q() {
        return b("webengage_prefs.txt").getBoolean("install_referrer_set", true);
    }
}
