package com.google.android.gms.internal.auth;

import android.os.StrictMode;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import defpackage.ea4;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzda implements ea4 {

    @GuardedBy("SharedPreferencesLoader.class")
    public static final Map<String, zzda> a = new ArrayMap();

    public static zzda a() {
        zzda zzdaVar;
        if (zzcc.zza()) {
            throw null;
        }
        synchronized (zzda.class) {
            zzdaVar = a.get(null);
            if (zzdaVar == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return zzdaVar;
    }

    public static synchronized void b() {
        Map<String, zzda> map = a;
        Iterator<zzda> it = map.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw null;
        }
        map.clear();
    }

    @Override // defpackage.ea4
    public final Object zzb(String str) {
        throw null;
    }
}
