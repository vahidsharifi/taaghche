package com.google.android.gms.common.internal.service;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import defpackage.i04;

/* JADX INFO: loaded from: classes.dex */
public final class Common {

    @NonNull
    @KeepForSdk
    public static final Api<Api.ApiOptions.NoOptions> API;

    @NonNull
    @KeepForSdk
    public static final Api.ClientKey<zah> CLIENT_KEY;
    public static final Api.AbstractClientBuilder<zah, Api.ApiOptions.NoOptions> a;
    public static final zae zaa;

    static {
        Api.ClientKey<zah> clientKey = new Api.ClientKey<>();
        CLIENT_KEY = clientKey;
        i04 i04Var = new i04();
        a = i04Var;
        API = new Api<>("Common.API", i04Var, clientKey);
        zaa = new zae();
    }
}
