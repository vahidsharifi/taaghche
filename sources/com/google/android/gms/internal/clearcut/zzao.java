package com.google.android.gms.internal.clearcut;

import android.net.Uri;
import defpackage.i54;
import defpackage.m54;
import defpackage.s54;

/* JADX INFO: loaded from: classes2.dex */
public final class zzao {
    public final String a;
    public final Uri b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;

    public zzao(Uri uri) {
        this(null, uri, "", "", false, false);
    }

    public zzao(String str, Uri uri, String str2, String str3, boolean z, boolean z2) {
        this.a = str;
        this.b = uri;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = z2;
    }

    public final <T> zzae<T> zza(String str, T t, zzan<T> zzanVar) {
        Object obj = zzae.g;
        return new s54(this, str, t, zzanVar);
    }

    public final zzae<Boolean> zzc(String str, boolean z) {
        Object obj = zzae.g;
        return new i54(this, str, Boolean.FALSE);
    }

    public final zzao zzc(String str) {
        boolean z = this.e;
        if (z) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        return new zzao(this.a, this.b, str, this.d, z, this.f);
    }

    public final zzao zzd(String str) {
        return new zzao(this.a, this.b, this.c, str, this.e, this.f);
    }

    public final zzae<String> zza(String str, String str2) {
        Object obj = zzae.g;
        return new m54(this, str);
    }
}
