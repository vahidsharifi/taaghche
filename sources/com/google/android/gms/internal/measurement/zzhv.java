package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import defpackage.lk4;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhv implements lk4 {

    @GuardedBy("SharedPreferencesLoader.class")
    public static final Map<String, zzhv> a = new ArrayMap();

    public static zzhv a() {
        zzhv zzhvVar;
        if (zzgw.zza()) {
            throw null;
        }
        synchronized (zzhv.class) {
            zzhvVar = a.get(null);
            if (zzhvVar == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return zzhvVar;
    }

    public static synchronized void b() {
        Map<String, zzhv> map = a;
        Iterator<zzhv> it = map.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw null;
        }
        map.clear();
    }

    @Override // defpackage.lk4
    public final Object zzb(String str) {
        throw null;
    }
}
