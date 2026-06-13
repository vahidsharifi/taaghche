package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import defpackage.ea4;
import defpackage.z94;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcg implements ea4 {

    @GuardedBy("ConfigurationContentLoader.class")
    public static final Map<Uri, zzcg> g = new ArrayMap();
    public static final String[] zza = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public final z94 c;
    public final Object d;
    public volatile Map<String, String> e;

    @GuardedBy("this")
    public final List<zzch> f;

    public zzcg(ContentResolver contentResolver, Uri uri) {
        z94 z94Var = new z94(this);
        this.c = z94Var;
        this.d = new Object();
        this.f = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.a = contentResolver;
        this.b = uri;
        contentResolver.registerContentObserver(uri, false, z94Var);
    }

    public static synchronized void a() {
        for (zzcg zzcgVar : g.values()) {
            zzcgVar.a.unregisterContentObserver(zzcgVar.c);
        }
        g.clear();
    }

    public static zzcg zza(ContentResolver contentResolver, Uri uri) {
        zzcg zzcgVar;
        synchronized (zzcg.class) {
            Map<Uri, zzcg> map = g;
            zzcgVar = map.get(uri);
            if (zzcgVar == null) {
                try {
                    zzcg zzcgVar2 = new zzcg(contentResolver, uri);
                    try {
                        map.put(uri, zzcgVar2);
                    } catch (SecurityException unused) {
                    }
                    zzcgVar = zzcgVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return zzcgVar;
    }

    @Override // defpackage.ea4
    public final /* bridge */ /* synthetic */ Object zzb(String str) {
        Map<String, String> map;
        Map<String, String> mapEmptyMap = this.e;
        if (mapEmptyMap == null) {
            synchronized (this.d) {
                mapEmptyMap = this.e;
                if (mapEmptyMap == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        map = (Map) zzci.zza(new zzcj() { // from class: com.google.android.gms.internal.auth.zzce
                            @Override // com.google.android.gms.internal.auth.zzcj
                            public final Object zza() {
                                return this.zza.zzc();
                            }
                        });
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        map = null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                    this.e = map;
                    mapEmptyMap = map;
                }
            }
        }
        if (mapEmptyMap == null) {
            mapEmptyMap = Collections.emptyMap();
        }
        return mapEmptyMap.get(str);
    }

    public final /* synthetic */ Map zzc() {
        Cursor cursorQuery = this.a.query(this.b, zza, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map arrayMap = count <= 256 ? new ArrayMap(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                arrayMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return arrayMap;
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.auth.zzch>] */
    public final void zze() {
        synchronized (this.d) {
            this.e = null;
            zzcz.h.incrementAndGet();
        }
        synchronized (this) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((zzch) it.next()).zza();
            }
        }
    }
}
