package com.google.android.gms.auth.account;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzal;
import com.google.android.gms.internal.auth.zzam;
import defpackage.gg4;

/* JADX INFO: loaded from: classes.dex */
public class WorkAccount {

    @NonNull
    public static final Api<Api.ApiOptions.NoOptions> API;

    @NonNull
    @Deprecated
    public static final WorkAccountApi WorkAccountApi;
    public static final Api.AbstractClientBuilder<zzam, Api.ApiOptions.NoOptions> a;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        gg4 gg4Var = new gg4();
        a = gg4Var;
        API = new Api<>("WorkAccount.API", gg4Var, clientKey);
        WorkAccountApi = new zzal();
    }

    @NonNull
    public static WorkAccountClient getClient(@NonNull Activity activity) {
        return new WorkAccountClient(activity);
    }

    @NonNull
    public static WorkAccountClient getClient(@NonNull Context context) {
        return new WorkAccountClient(context);
    }
}
