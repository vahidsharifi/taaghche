package com.google.android.gms.phenotype;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import defpackage.q74;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zza {
    public static final ConcurrentHashMap<Uri, zza> f = new ConcurrentHashMap<>();
    public static final String[] g = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public volatile Map<String, String> e;
    public final Object d = new Object();
    public final q74 c = new q74(this);

    public zza(ContentResolver contentResolver, Uri uri) {
        this.a = contentResolver;
        this.b = uri;
    }

    public static zza zza(ContentResolver contentResolver, Uri uri) {
        ConcurrentHashMap<Uri, zza> concurrentHashMap = f;
        zza zzaVar = concurrentHashMap.get(uri);
        if (zzaVar != null) {
            return zzaVar;
        }
        zza zzaVar2 = new zza(contentResolver, uri);
        zza zzaVarPutIfAbsent = concurrentHashMap.putIfAbsent(uri, zzaVar2);
        if (zzaVarPutIfAbsent != null) {
            return zzaVarPutIfAbsent;
        }
        contentResolver.registerContentObserver(uri, false, zzaVar2.c);
        return zzaVar2;
    }

    public final Map<String, String> a() {
        HashMap map = new HashMap();
        Cursor cursorQuery = this.a.query(this.b, g, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                } finally {
                    cursorQuery.close();
                }
            }
        }
        return map;
    }

    public final Map<String, String> zza() {
        Map<String, String> mapA = PhenotypeFlag.a("gms:phenotype:phenotype_flag:debug_disable_caching") ? a() : this.e;
        if (mapA == null) {
            synchronized (this.d) {
                mapA = this.e;
                if (mapA == null) {
                    mapA = a();
                    this.e = (HashMap) mapA;
                }
            }
        }
        return mapA;
    }

    public final void zzb() {
        synchronized (this.d) {
            this.e = null;
        }
    }
}
