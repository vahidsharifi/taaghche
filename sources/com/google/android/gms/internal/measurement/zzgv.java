package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import defpackage.nj4;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgv {
    public static HashMap<String, String> b;
    public static Object g;
    public static final Uri zza = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri zzb = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern zzc = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern zzd = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    public static final AtomicBoolean a = new AtomicBoolean();
    public static final HashMap<String, Boolean> c = new HashMap<>();
    public static final HashMap<String, Integer> d = new HashMap<>();
    public static final HashMap<String, Long> e = new HashMap<>();
    public static final HashMap<String, Float> f = new HashMap<>();
    public static final String[] h = new String[0];

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzgv.class) {
            if (b == null) {
                a.set(false);
                b = new HashMap<>();
                g = new Object();
                contentResolver.registerContentObserver(zza, true, new nj4());
            } else if (a.getAndSet(false)) {
                b.clear();
                c.clear();
                d.clear();
                e.clear();
                f.clear();
                g = new Object();
            }
            Object obj = g;
            if (b.containsKey(str)) {
                String str3 = b.get(str);
                if (str3 != null) {
                    str = str3;
                }
                return str;
            }
            int length = h.length;
            Cursor cursorQuery = contentResolver.query(zza, null, null, new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    synchronized (zzgv.class) {
                        if (obj == g) {
                            b.put(str, null);
                        }
                    }
                    return null;
                }
                String string = cursorQuery.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                synchronized (zzgv.class) {
                    if (obj == g) {
                        b.put(str, string);
                    }
                }
                return string != null ? string : null;
            } finally {
            }
            cursorQuery.close();
        }
    }
}
