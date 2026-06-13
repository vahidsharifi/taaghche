package com.google.android.gms.internal.measurement;

import android.net.Uri;
import defpackage.tk4;
import defpackage.uk4;
import defpackage.wk4;
import defpackage.yk4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhr {
    public final Uri a;
    public final String b;
    public final String c;
    public final boolean d;

    public zzhr(Uri uri) {
        this(uri, false);
    }

    public zzhr(Uri uri, boolean z) {
        this.a = uri;
        this.b = "";
        this.c = "";
        this.d = z;
    }

    public final zzhr zza() {
        if (this.b.isEmpty()) {
            return new zzhr(this.a, true);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzhu<Double> zzb(String str, double d) {
        return new wk4(this, Double.valueOf(-3.0d));
    }

    public final zzhu<Long> zzc(String str, long j) {
        return new tk4(this, str, Long.valueOf(j));
    }

    public final zzhu<String> zzd(String str, String str2) {
        return new yk4(this, str, str2);
    }

    public final zzhu<Boolean> zze(String str, boolean z) {
        return new uk4(this, str, Boolean.valueOf(z));
    }
}
