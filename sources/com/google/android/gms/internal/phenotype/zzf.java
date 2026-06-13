package com.google.android.gms.internal.phenotype;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import defpackage.fi4;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class zzf {
    public static HashMap<String, String> f;
    public static Object k;
    public static boolean l;
    public static final Uri a = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri b = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern d = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    public static final AtomicBoolean e = new AtomicBoolean();
    public static final HashMap<String, Boolean> g = new HashMap<>();
    public static final HashMap<String, Integer> h = new HashMap<>();
    public static final HashMap<String, Long> i = new HashMap<>();
    public static final HashMap<String, Float> j = new HashMap<>();
    public static String[] m = new String[0];

    public static void a(ContentResolver contentResolver) {
        if (f == null) {
            e.set(false);
            f = new HashMap<>();
            k = new Object();
            l = false;
            contentResolver.registerContentObserver(a, true, new fi4());
            return;
        }
        if (e.getAndSet(false)) {
            f.clear();
            g.clear();
            h.clear();
            i.clear();
            j.clear();
            k = new Object();
            l = false;
        }
    }

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzf.class) {
            a(contentResolver);
            Object obj = k;
            if (f.containsKey(str)) {
                String str3 = f.get(str);
                return str3 != null ? str3 : null;
            }
            for (String str4 : m) {
                if (str.startsWith(str4)) {
                    if (!l || f.isEmpty()) {
                        String[] strArr = m;
                        HashMap<String, String> map = f;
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
                        l = true;
                        if (f.containsKey(str)) {
                            String str5 = f.get(str);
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
                        synchronized (zzf.class) {
                            if (obj == k) {
                                f.put(str, string);
                            }
                        }
                        return string != null ? string : null;
                    }
                } finally {
                    if (cursorQuery2 != null) {
                    }
                }
            }
            synchronized (zzf.class) {
                if (obj == k) {
                    f.put(str, null);
                }
            }
            if (cursorQuery2 != null) {
            }
            return null;
        }
    }

    public static boolean zza(ContentResolver contentResolver, String str, boolean z) {
        Object obj;
        synchronized (zzf.class) {
            a(contentResolver);
            obj = k;
        }
        HashMap<String, Boolean> map = g;
        Boolean boolValueOf = Boolean.valueOf(z);
        synchronized (zzf.class) {
            if (map.containsKey(str)) {
                Boolean bool = map.get(str);
                if (bool != null) {
                    boolValueOf = bool;
                }
            } else {
                boolValueOf = null;
            }
        }
        Boolean bool2 = boolValueOf;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        String strZza = zza(contentResolver, str, (String) null);
        if (strZza != null && !strZza.equals("")) {
            if (c.matcher(strZza).matches()) {
                z = true;
                bool2 = Boolean.TRUE;
            } else if (d.matcher(strZza).matches()) {
                z = false;
                bool2 = Boolean.FALSE;
            }
        }
        synchronized (zzf.class) {
            if (obj == k) {
                map.put(str, bool2);
                f.remove(str);
            }
        }
        return z;
    }
}
