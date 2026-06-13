package com.google.android.gms.internal.clearcut;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import androidx.annotation.GuardedBy;
import defpackage.b44;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzab {
    public static final ConcurrentHashMap<Uri, zzab> h = new ConcurrentHashMap<>();
    public static final String[] i = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public volatile Map<String, String> e;
    public final Object d = new Object();
    public final Object f = new Object();

    @GuardedBy("listenersLock")
    public final List<zzad> g = new ArrayList();
    public final b44 c = new b44(this);

    public zzab(ContentResolver contentResolver, Uri uri) {
        this.a = contentResolver;
        this.b = uri;
    }

    public static zzab zza(ContentResolver contentResolver, Uri uri) {
        ConcurrentHashMap<Uri, zzab> concurrentHashMap = h;
        zzab zzabVar = concurrentHashMap.get(uri);
        if (zzabVar != null) {
            return zzabVar;
        }
        zzab zzabVar2 = new zzab(contentResolver, uri);
        zzab zzabVarPutIfAbsent = concurrentHashMap.putIfAbsent(uri, zzabVar2);
        if (zzabVarPutIfAbsent != null) {
            return zzabVarPutIfAbsent;
        }
        zzabVar2.a.registerContentObserver(zzabVar2.b, false, zzabVar2.c);
        return zzabVar2;
    }

    public final Map<String, String> a() {
        try {
            HashMap map = new HashMap();
            Cursor cursorQuery = this.a.query(this.b, i, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                }
                cursorQuery.close();
            }
            return map;
        } catch (SQLiteException | SecurityException unused) {
            return null;
        }
    }

    public final Map<String, String> zzg() {
        Map<String, String> mapA = zzae.b("gms:phenotype:phenotype_flag:debug_disable_caching") ? a() : this.e;
        if (mapA == null) {
            synchronized (this.d) {
                mapA = this.e;
                if (mapA == null) {
                    mapA = a();
                    this.e = (HashMap) mapA;
                }
            }
        }
        return mapA != null ? mapA : Collections.emptyMap();
    }

    public final void zzh() {
        synchronized (this.d) {
            this.e = null;
        }
    }
}
