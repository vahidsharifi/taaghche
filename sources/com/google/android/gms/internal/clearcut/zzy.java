package com.google.android.gms.internal.clearcut;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import defpackage.yt4;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class zzy {
    public static HashMap<String, String> d;
    public static Object i;
    public static boolean j;
    public static final Uri a = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri b = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern zzcr = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern zzcs = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    public static final AtomicBoolean c = new AtomicBoolean();
    public static final HashMap<String, Boolean> e = new HashMap<>();
    public static final HashMap<String, Integer> f = new HashMap<>();
    public static final HashMap<String, Long> g = new HashMap<>();
    public static final HashMap<String, Float> h = new HashMap<>();
    public static String[] k = new String[0];

    public static <T> T a(HashMap<String, T> map, String str, T t) {
        synchronized (zzy.class) {
            if (!map.containsKey(str)) {
                return null;
            }
            T t2 = map.get(str);
            if (t2 != null) {
                t = t2;
            }
            return t;
        }
    }

    public static void b(ContentResolver contentResolver) {
        if (d == null) {
            c.set(false);
            d = new HashMap<>();
            i = new Object();
            j = false;
            contentResolver.registerContentObserver(a, true, new yt4());
            return;
        }
        if (c.getAndSet(false)) {
            d.clear();
            e.clear();
            f.clear();
            g.clear();
            h.clear();
            i = new Object();
            j = false;
        }
    }

    public static long getLong(ContentResolver contentResolver, String str, long j2) {
        Object obj;
        synchronized (zzy.class) {
            b(contentResolver);
            obj = i;
        }
        long j3 = 0;
        Long lValueOf = (Long) a(g, str, 0L);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        String strZza = zza(contentResolver, str, (String) null);
        if (strZza != null) {
            try {
                long j4 = Long.parseLong(strZza);
                lValueOf = Long.valueOf(j4);
                j3 = j4;
            } catch (NumberFormatException unused) {
            }
        }
        HashMap<String, Long> map = g;
        synchronized (zzy.class) {
            if (obj == i) {
                map.put(str, lValueOf);
                d.remove(str);
            }
        }
        return j3;
    }

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzy.class) {
            b(contentResolver);
            Object obj = i;
            if (d.containsKey(str)) {
                String str3 = d.get(str);
                return str3 != null ? str3 : null;
            }
            for (String str4 : k) {
                if (str.startsWith(str4)) {
                    if (!j || d.isEmpty()) {
                        String[] strArr = k;
                        HashMap<String, String> map = d;
                        Cursor cursorQuery = contentResolver.query(b, null, null, strArr, null);
                        TreeMap treeMap = new TreeMap();
                        if (cursorQuery != null) {
                            while (cursorQuery.moveToNext()) {
                                try {
                                    treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
                                } finally {
                                    cursorQuery.close();
                                }
                            }
                        }
                        map.putAll(treeMap);
                        j = true;
                        if (d.containsKey(str)) {
                            String str5 = d.get(str);
                            return str5 != null ? str5 : null;
                        }
                    }
                    return null;
                }
            }
            Cursor cursorQuery2 = contentResolver.query(a, null, null, new String[]{str}, null);
            if (cursorQuery2 != null) {
                try {
                    if (cursorQuery2.moveToFirst()) {
                        String string = cursorQuery2.getString(1);
                        if (string != null && string.equals(null)) {
                            string = null;
                        }
                        synchronized (zzy.class) {
                            if (obj == i) {
                                d.put(str, string);
                            }
                        }
                        return string != null ? string : null;
                    }
                } finally {
                    if (cursorQuery2 != null) {
                    }
                }
            }
            synchronized (zzy.class) {
                if (obj == i) {
                    d.put(str, null);
                }
            }
            if (cursorQuery2 != null) {
            }
            return null;
        }
    }

    public static boolean zza(ContentResolver contentResolver, String str, boolean z) {
        Object obj;
        synchronized (zzy.class) {
            b(contentResolver);
            obj = i;
        }
        HashMap<String, Boolean> map = e;
        Boolean bool = (Boolean) a(map, str, Boolean.valueOf(z));
        if (bool != null) {
            return bool.booleanValue();
        }
        String strZza = zza(contentResolver, str, (String) null);
        if (strZza != null && !strZza.equals("")) {
            if (zzcr.matcher(strZza).matches()) {
                z = true;
                bool = Boolean.TRUE;
            } else if (zzcs.matcher(strZza).matches()) {
                z = false;
                bool = Boolean.FALSE;
            }
        }
        synchronized (zzy.class) {
            if (obj == i) {
                map.put(str, bool);
                d.remove(str);
            }
        }
        return z;
    }
}
