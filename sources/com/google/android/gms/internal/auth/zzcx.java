package com.google.android.gms.internal.auth;

import android.net.Uri;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.bb4;
import defpackage.ra4;
import defpackage.va4;
import defpackage.ya4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcx {
    public final Uri a;
    public final String b;
    public final String c;
    public final boolean d;

    public zzcx(Uri uri) {
        this(uri, false);
    }

    public zzcx(Uri uri, boolean z) {
        this.a = uri;
        this.b = "";
        this.c = "";
        this.d = z;
    }

    public final zzcx zza() {
        if (this.b.isEmpty()) {
            return new zzcx(this.a, true);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzcz<Double> zzb(String str, double d) {
        return new ya4(this, str, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
    }

    public final zzcz<Long> zzc(String str, long j) {
        return new ra4(this, str, Long.valueOf(j));
    }

    public final zzcz<Boolean> zzd(String str, boolean z) {
        return new va4(this, str, Boolean.valueOf(z));
    }

    public final <T> zzcz<T> zze(String str, T t, zzhl zzhlVar) {
        return new bb4(this, t);
    }
}
