package com.google.android.gms.phenotype;

import android.net.Uri;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.phenotype.zzd;
import com.google.android.gms.internal.phenotype.zze;
import defpackage.cp4;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class Phenotype {
    public static final Api.AbstractClientBuilder<zze, Api.ApiOptions.NoOptions> a;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        cp4 cp4Var = new cp4();
        a = cp4Var;
        new Api("Phenotype.API", cp4Var, clientKey);
        new zzd();
    }

    @KeepForSdk
    public static Uri getContentProviderUri(String str) {
        String strValueOf = String.valueOf(Uri.encode(str));
        return Uri.parse(strValueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(strValueOf) : new String("content://com.google.android.gms.phenotype/"));
    }
}
